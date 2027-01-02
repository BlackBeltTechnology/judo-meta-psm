package hu.blackbelt.judo.meta.psm.generator.engine;

/*-
 * #%L
 * Judo :: Psm :: Model
 * %%
 * Copyright (C) 2018 - 2027 BlackBelt Technology
 * %%
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * This Source Code may also be made available under the following Secondary
 * Licenses when the conditions for such availability set forth in the Eclipse
 * Public License, v. 2.0 are satisfied: GNU General Public License, version 2
 * with the GNU Classpath Exception which is
 * available at https://www.gnu.org/software/classpath/license.html.
 *
 * SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0
 * #L%
 */

import hu.blackbelt.judo.generator.commons.ModelGenerator;
import hu.blackbelt.judo.generator.commons.TemplateHelperFinder;
import hu.blackbelt.judo.meta.psm.runtime.PsmModel;
import hu.blackbelt.model.northwind.Demo;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.URIConverter;
import org.eclipse.emf.ecore.resource.URIHandler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * JNG-6462: in the YAML pipeline the generators run while psm2asm and psm2measure read the same {@code PsmModel}. The
 * engine must leave the URI settings of the shared resource set alone. The runs of the racing test can be raised with
 * {@code -DpsmGeneratorRaceRounds=...}.
 */
class PsmGeneratorSharedModelTest {

    private static final int ROUNDS = Integer.getInteger("psmGeneratorRaceRounds", 200);
    private static final File TARGET = new File("target/test-classes");

    private PsmModel psmModel;
    private ResourceSet resourceSet;
    private PsmGeneratorParameter parameter;

    @BeforeEach
    void setUp() throws Exception {
        psmModel = new Demo().fullDemo();
        resourceSet = psmModel.getResourceSet();
        LinkedHashMap<String, java.net.URI> uris = new LinkedHashMap<>();
        uris.put("base", new File(TARGET, "base").toURI());
        File output = new File(TARGET, "shared-model-test");
        parameter = PsmGeneratorParameter.psmGeneratorParameter()
                .psmModel(psmModel)
                .generatorContext(ModelGenerator.createGeneratorContext(
                        ModelGenerator.CreateGeneratorContextArgument.builder()
                                .descriptorName("test-project")
                                .uris(uris)
                                .helpers(TemplateHelperFinder.collectHelpersAsClass(getClass().getClassLoader()))
                                .build()))
                .targetDirectoryResolver(() -> output)
                .actorTypeTargetDirectoryResolver(a -> output)
                .extraContextVariables(() -> Map.of("extra", "extra"))
                .build();
    }

    @Test
    void generatorKeepsTheUriSettings() {
        URIConverter converter = resourceSet.getURIConverter();
        List<URIHandler> handlers = List.copyOf(converter.getURIHandlers());
        int resources = resourceSet.getResources().size();

        PsmGenerator.execute(parameter);

        assertSame(converter, resourceSet.getURIConverter());
        assertEquals(handlers, List.copyOf(resourceSet.getURIConverter().getURIHandlers()));
        assertEquals(resources, resourceSet.getResources().size());
    }

    /** A reader that looks up a URI handler fails when it meets the moment in which the handler list was emptied. */
    @Test
    void readerCanUseTheUriSettingsWhileAGeneratorRuns() throws Exception {
        URI uri = URI.createURI("file:/any.model");
        AtomicBoolean stop = new AtomicBoolean();
        CountDownLatch started = new CountDownLatch(1);
        ExecutorService executor = Executors.newSingleThreadExecutor();
        try {
            Future<Integer> reader = executor.submit(() -> {
                int failed = 0;
                while (!stop.get()) {
                    try {
                        resourceSet.getURIConverter().getURIHandler(uri);
                    } catch (RuntimeException e) {
                        failed++;
                    }
                    started.countDown();
                }
                return failed;
            });
            assertTrue(started.await(10, TimeUnit.SECONDS));
            for (int i = 0; i < ROUNDS; i++) {
                PsmGenerator.execute(parameter);
            }
            stop.set(true);
            assertEquals(0, reader.get(10, TimeUnit.SECONDS), "failed reads during " + ROUNDS + " generator runs");
        } finally {
            stop.set(true);
            executor.shutdownNow();
        }
    }
}
