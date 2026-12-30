## Context

Part of feature: **karaf45-jakarta-runtime**

## Upstream Changes

## Upstream Module Changes

### cxf-jaxrs-application-manager

**API Surface:**

- `src/main/java/hu/blackbelt/jaxrs/CxfServerManager.java: public void startApplication(final Long applicationId, final Application application, final Bundle registeringBundle, final List<Object> providers)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: public class BundleDelegatingClassLoader extends ClassLoader`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: public Bundle getBundle()`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: public void bundleChanged(BundleEvent event)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: public Object load(ClassLoader cl, Bus b)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: public Extension cloneNoObject()`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CxfOsgiActivator.java: public class CxfOsgiActivator implements BundleActivator`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CxfOsgiActivator.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CxfOsgiActivator.java: public void start(BundleContext context)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CxfOsgiActivator.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CxfOsgiActivator.java: public void stop(BundleContext context)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: public void removedService(ServiceReference<HttpService> reference, HttpService service)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: public void modifiedService(ServiceReference<HttpService> reference, HttpService service)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: public HttpService addingService(ServiceReference<HttpService> reference)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/ServletExporter.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/ServletExporter.java: public void updated(Dictionary properties) throws ConfigurationException`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public class CxfServerManagerTest`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public void setUp() throws Exception`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: @Override`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public Bus getBus()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public void tearDown()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public void usesBundleThatRegisteredTheApplication()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public void usesBundleOfApplicationClassWhenServiceIsAlreadyUnregistered()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public void keepsBundleOnRestart()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: @Override`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: @Override`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public Map<String, Object> getProperties()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public String get()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: @Override`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public Bundle getBundle()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: @Override`


**Files changed:** 27

- `AGENTS.md`

- `CHANGELOG.md`

- `README.md`

- `examples/echo/Echo.java`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/application-management/spec.md`

- `.../specs/cxf-server/spec.md`

- `.../specs/providers/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`

- `.../hu/blackbelt/jaxrs/ApplicationManager.java`

- `.../java/hu/blackbelt/jaxrs/ApplicationStore.java`

- `.../java/hu/blackbelt/jaxrs/CxfServerManager.java`

- `.../java/hu/blackbelt/jaxrs/ServerManager.java`

- `.../hu/blackbelt/jaxrs/SharedProviderStore.java`

- `.../jaxrs/application/BasicApplication.java`

- `.../jaxrs/osgi/BundleDelegatingClassLoader.java`


### karaf-features


**Files changed:** 20

- `AGENTS.md`

- `karaf-features-apache-arrow/pom.xml`

- `.../src/main/feature/feature.xml`

- `karaf-features-common/pom.xml`

- `karaf-features-common/src/main/feature/feature.xml`

- `karaf-features-eclipse-emf/pom.xml`

- `karaf-features-google/pom.xml`

- `karaf-features-google/src/main/feature/feature.xml`

- `karaf-features-jackson/pom.xml`

- `.../src/main/feature/feature.xml`

- `karaf-features-jasperreports/pom.xml`

- `karaf-features-jxls/pom.xml`

- `.../src/main/feature/feature.xml`

- `karaf-features-xdocreport/pom.xml`

- `.../src/main/feature/feature.xml`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`


### mapper


**Files changed:** 10

- `AGENTS.md`

- `README.md`

- `.../blackbelt/mapper/itest/CoercerServiceTest.java`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../karaf45-jakarta-runtime/specs/features/spec.md`

- `.../specs/mapper-itest/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`


### openapi-generator-cxf-jaxrs-client-osgi-ds

**API Surface:**

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public class JakartaOutputTest`

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public static final TemporaryFolder OUTPUT = new TemporaryFolder()`

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public static void generate()`

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public void generatedFilesDoNotUseOldApis()`

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public void generatedCodeUsesJakarta()`

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public void generatedPomTargetsCxf4()`


**Files changed:** 17

- `AGENTS.md`

- `README.md`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../karaf45-jakarta-runtime/specs/codegen/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`

- `.../codegen/JavaCXFClientOsgiDsCodegen.java`

- `.../resources/JavaJaxRS/cxf/osgi/ds/api.mustache`

- `.../JavaJaxRS/cxf/osgi/ds/api_test.mustache`

- `.../resources/JavaJaxRS/cxf/osgi/ds/model.mustache`

- `.../cxf/osgi/ds/modelServiceActivator.mustache`

- `.../resources/JavaJaxRS/cxf/osgi/ds/pojo.mustache`

- `.../resources/JavaJaxRS/cxf/osgi/ds/pom.mustache`

- `.../hu/blackbelt/openapi/JakartaOutputTest.java`


### osgi-asciidoc-converter


**Files changed:** 8

- `AGENTS.md`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../karaf45-jakarta-runtime/specs/itest/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`


### osgi-configuration-mapper

**API Surface:**

- `src/test/java/hu/blackbelt/configuration/mapper/DefaultTemplatedConfigSetTest.java: public void init() throws IOException, InvalidSyntaxException, InterruptedException`


**Files changed:** 12

- `AGENTS.md`

- `CONTRIBUTING.md`

- `README.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/configuration-mapper/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`

- `src/main/bindings/SkipElementProperties.xjc`

- `.../OsgiTemplatedConfigurationSetHandler.java`

- `.../mapper/DefaultTemplatedConfigSetTest.java`


### java-embedded-compiler


**Files changed:** 22

- `AGENTS.md`

- `CONTRIBUTING.md`

- `README.md`

- `java-embedded-compiler-ecj/pom.xml`

- `.../compiler/ecj/EclipseCompilerUtilTest.java`

- `.../rest/northwind/services/CategoryInfo.java`

- `.../rest/northwind/services/CategoryInfo.java`

- `.../src/test/resources/jakarta.ws.rs-api-4.0.0.jar`

- `.../src/test/resources/javax.ws.rs-api-2.1.1.jar`

- `java-embedded-compiler-jdt/pom.xml`

- `.../api/filemanager/JdtCompilerUtilTest.java`

- `.../rest/northwind/services/CategoryInfo.java`

- `.../rest/northwind/services/CategoryInfo.java`

- `.../src/test/resources/jakarta.ws.rs-api-4.0.0.jar`

- `.../src/test/resources/javax.ws.rs-api-2.1.1.jar`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/integration-tests/spec.md`


### osgi-email


**Files changed:** 14

- `AGENTS.md`

- `README.md`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/integration-tests/spec.md`

- `.../specs/karaf-features/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `osgi-email-itest/pom.xml`

- `.../src/test/resources/test-features.xml`

- `osgi-email-karaf-features/pom.xml`

- `.../src/main/feature/feature.xml`

- `pom.xml`


### judo-meta-jql


**Files changed:** 8

- `AGENTS.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/osgi-itest/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-jsl


**Files changed:** 7

- `AGENTS.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-zeta


**Files changed:** 12

- `AGENTS.md`

- `README.md`

- `docs/validation/architecture/overview.md`

- `docs/validation/reference/troubleshooting.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `.../java/hu/blackbelt/judo/zeta/itest/AGENTS.md`

- `osgi-itest/src/test/resources/AGENTS.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### osgi-filestore

**API Surface:**

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: @Override`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: public String getCharacterEncoding()`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: @Override`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: public String getContentType()`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: @Override`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: public int getContentLength()`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: @Override`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: public long contentLength()`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: @Override`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: public InputStream getInputStream() throws IOException`

- `filestore-servlet/src/test/java/hu/blackbelt/osgi/filestore/servlet/MultipartLimitsTest.java: @Override`

- `filestore-servlet/src/test/java/hu/blackbelt/osgi/filestore/servlet/MultipartLimitsTest.java: public boolean isFinished()`

- `filestore-servlet/src/test/java/hu/blackbelt/osgi/filestore/servlet/MultipartLimitsTest.java: @Override`

- `filestore-servlet/src/test/java/hu/blackbelt/osgi/filestore/servlet/MultipartLimitsTest.java: public boolean isReady()`

- `filestore-servlet/src/test/java/hu/blackbelt/osgi/filestore/servlet/MultipartLimitsTest.java: @Override`

- `filestore-servlet/src/test/java/hu/blackbelt/osgi/filestore/servlet/MultipartLimitsTest.java: public void setReadListener(final ReadListener listener)`


**Files changed:** 25

- `AGENTS.md`

- `filestore-itest/pom.xml`

- `.../osgi/filestore/itest/FilestoreTest.java`

- `filestore-servlet/pom.xml`

- `.../hu/blackbelt/osgi/filestore/servlet/AGENTS.md`

- `.../filestore/servlet/AbstractUploadListener.java`

- `.../osgi/filestore/servlet/DownloadServlet.java`

- `.../filestore/servlet/JakartaUploadContext.java`

- `.../osgi/filestore/servlet/UploadAction.java`

- `.../osgi/filestore/servlet/UploadListener.java`

- `.../osgi/filestore/servlet/UploadServlet.java`

- `.../osgi/filestore/servlet/UploadUtils.java`

- `.../filestore/servlet/utils/CorsProcessor.java`

- `.../osgi/filestore/servlet/BlankTokenTest.java`

- `.../filestore/servlet/MultipartLimitsTest.java`

- `.../servlet/ServletConfigurationWarningTest.java`

- `.../osgi/filestore/servlet/WithoutOsgiTest.java`

- `.../filestore/servlet/utils/CorsProcessorTest.java`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`



## Module: judo-meta-psm

### Module Architecture (from AGENTS.md)

# judo-meta-psm — module agent doctrine

## Module purpose

`judo-meta-psm` owns the **PSM (Platform Specific Model)** — the first model in
the JUDO transformation chain and the point at which a business application
stops being source text and becomes a typed, validated graph. A source model
(JUDO SDL / ESM) is *compiled into* PSM; PSM is then transformed *downstream*
into ASM plus a measure model, which is what the runtime actually executes. PSM
is therefore the widest of the three: ESM upstream is the author-facing
shorthand a modeller writes, ASM downstream is the narrowed, execution-oriented
form; PSM is the complete, canonical, fully-resolved statement of the
application that both sides are checked against.

What "complete" means is visible in the `psm.ecore` subpackage layout
(`nsURI http://blackbelt.hu/judo/meta/psm`, nine subpackages, one namespace URI
each):

| Subpackage | What it settles |
|---|---|
| `namespace` | `Model` / `Package` / `NamedElement` / `NamespaceElement` and `Annotation`(`Detail`) — the containment tree and the `Model::Package::Element` FQN space every other subpackage names into. |
| `type` | The primitive vocabulary: `StringType`, `NumericType`, `BooleanType`, `DateType`, `TimestampType`, `TimeType`, `BinaryType`, `PasswordType`, `EnumerationType` + `EnumerationMember`, `CustomType`, `XMLType`, plus `RegExp` / `Cardinality`. |
| `data` | The persisted domain: `EntityType` with `Attribute`, `AssociationEnd`, `Containment` (`Relation`/`EntityMember` hierarchies), `BoundOperation` + `OperationBody`, and `EntitySequence`/`NamespaceSequence`. |
| `constraint` | `InvariantConstraint` — declarative invariants attached to model elements. |
| `script` | The `Script` datatype: a JCL body carried as a typed value on an element. |
| `derived` | Computed data: `DataProperty`, `NavigationProperty`, `StaticData`, `StaticNavigation` and the expression types (`ReferenceExpressionType`, `DataExpressionType`, `AttributeSelectorType`, `LogicalExpressionType`, `ExpressionDialect`). |
| `service` | The exposed API: `MappedTransferObjectType` / `UnmappedTransferObjectType`, `TransferAttribute`, `TransferObjectRelation`, `UnboundOperation`, `BoundTransferOperation`, `Parameter`, `TransferOperationBehaviour`. |
| `accesspoint` | `ActorType` / `MappedActorType` — who may reach which services. |
| `measure` | `Measure`, `BaseMeasure` terms via `MeasureDefinitionTerm`, `DerivedMeasure`, `Unit`, `DurationUnit`/`DurationType` and `MeasuredType`, so a numeric attribute can declare the unit it is expressed in (aligned with `judo-meta-measure`). |

Because PSM is the contract every downstream transformation trusts, this module
also carries the enforcement: the EVL rule tree rooted at
`model/src/main/epsilon/validations/psm.evl` (imports per domain —
`data/`, `derived/`, `service/`, `type/`, `measure/`, `namespace/`,
`accesspoint/`) with a mirrored set of Zeta Java rules under
`model/src/main/java/hu/blackbelt/judo/meta/psm/validation/rules/`. Beyond the
metamodel, the repository ships a Handlebars + SpEL **generator engine** and a
Maven plugin that drives it, so downstream projects generate code from a PSM
model as a normal build step.

**Repository:** BlackBeltTechnology/judo-meta-psm ·
**Artifact:** `hu.blackbelt.judo.meta:hu.blackbelt.judo.meta.psm`
(packaging `pom`, version `${revision}` = `1.3.0-SNAPSHOT`) ·
**License:** EPL-2.0 · **Java:** 21 ·
**Build:** Maven 3.9.4 / Eclipse Tycho 4.0.13.

## Reactor map

The root `pom.xml` declares its `<modules>` inside the `modules` profile, active
unless `-DskipModules=true`. Build order is the declared order — `model`
produces the artifact everything else consumes.

<modules>
  <module>model</module>
  <module>northwind-model</module>
  <module>model-test</module>
  <module>generator-engine</module>
  <module>generator-maven-plugin</module>
  <module>generator-maven-plugin-test</module>
  <module>osgi</module>
  <module>osgi-itest</module>
  <module>feature</module>
  <module>site</module>
</modules>

| Module | Artifact / packaging | What it contributes |
|---|---|---|
| `model` | `…psm.model`, `eclipse-plugin` | The metamodel and everything derived from it: `model/model/psm.ecore` + `.genmodel`, the MWE2 workflow under `src/workflow/` that regenerates `src-gen/`, the per-domain EVL validation tree under `src/main/epsilon/validations/`, and the hand-written runtime (`PsmUtils`, the Epsilon validator wiring, the Zeta validation rules, and the CLI entry point under `.../psm/cli/`). |
| `northwind-model` | `…psm.model.northwind`, `bundle` | The Northwind reference PSM model built programmatically in Java (entities, services, types, measures, extensions), published as an OSGi bundle so every other module and downstream consumer validates against one realistic non-toy model instead of ad-hoc fixtures. |
| `model-test` | `…psm.model.test`, `jar` | JUnit 5 + AssertJ proof of the validation contract: per-domain validation suites run against models constructed in-code with the EMF builders and against the Northwind model, so a rule regression fails the build. |
| `generator-engine` | `judo-psm-generator-engine`, `bundle` | The generation runtime: reads a PSM model plus a YAML project descriptor, evaluates SpEL expressions and renders Handlebars templates. Supports parallel generation, checksum-based change tracking and the layered template-override mechanism. |
| `generator-maven-plugin` | `judo-psm-generator-maven-plugin`, `maven-plugin` | Exposes the engine as build goals — `generate`, `reset-checksum`, `clean`, `calculate-checksum`, `synchronize-gitignore` — so a downstream project generates from PSM without embedding the engine. Ships m2e lifecycle metadata for in-IDE incremental builds. |
| `generator-maven-plugin-test` | `judo-psm-generator-maven-plugin-test`, `jar` | Executes the plugin's goals for real and asserts the output, including the `base`/`override` template-layering fixtures and a post-build verifier — the check unit tests of the engine cannot make. |
| `osgi` | `…psm.osgi`, `bundle` | Repackages `model` for non-Eclipse OSGi containers, shipping `PsmModelBundleTracker`, which discovers models advertised by the `Psm-Models` manifest header and registers them as OSGi services. |
| `osgi-itest` | `…psm.osgi.itest`, `jar` | Pax Exam integration tests that boot an Apache Karaf container and assert the bundle resolves, the services register and validation runs in a live container. |
| `feature` | `…psm.feature`, `eclipse-feature` | Installable Eclipse feature grouping the plugin for IDE consumption. Descriptor-only module, no sources. |
| `site` | `…psm.site`, `eclipse-repository` | Builds the P2 update site consumed by "Install New Software" and by downstream Tycho builds. Its category P2 URLs carry hardcoded versions (see `update-category-versions`). |

`targetdefinition/` is not a reactor module — it holds the Tycho target
platform definition the Tycho builds resolve against.

## Build commands

All builds use the Maven wrapper. Java 21 is required.

```bash
# Full build
./mvnw clean install

# Run all tests
./mvnw clean test

# Build a specific module
./mvnw -f model/pom.xml clean install
./mvnw -f generator-engine/pom.xml clean install

# Run a specific test class
./mvnw test -Dtest=PsmValidationDataTest

# Run a specific test method
./mvnw test -Dtest=PsmValidationDataTest#testMethodName

# Skip tests
./mvnw clean install -DskipTests

# Regenerate EMF model code from Ecore
./mvnw -f model/pom.xml clean generate-sources

# Update Eclipse site category versions
mvn clean install -P update-category-versions -f site/pom.xml
```

### Maven profiles

| Profile | Purpose |
|---|---|
| `modules` | Activates all submodules (default; activates when `!skipModules`) |
| `sign-artifacts` | Sign JARs with GPG for release distribution |
| `release-dummy` | Dummy distribution repository for local testing |
| `release-judong` | Deploy to JUDO Nexus repository |
| `release-central` | Deploy to Maven Central (OSSRH) |
| `generate-github-asciidoc-diagrams` | Generate diagram images for GitHub documentation |
| `update-source-code-license` | Update license headers in source files |

## Technology stack

- **Eclipse EMF 2.21+** — Ecore, GenModel, ResourceSet
- **Epsilon 2.8.0** — EVL validation and transformation runtime; `model` declares `epsilon-runtime-execution` `provided` (optional, only `PsmEpsilonValidator` needs it; callers declare Epsilon themselves, not transitive). See change: split-etl-artifacts.
- **MWE2** — code generation pipeline (EcoreGenerator → HelperGenerator → BuilderGenerator → RuntimeModelGenerator)
- **Handlebars 4.1.2** — template engine
- **Spring Expression Language 6.2.7** — expression evaluation in YAML descriptors and templates
- **Jackson 2.17.2** — YAML/JSON parsing of project descriptors
- **Tycho 4.0.13** — Eclipse plugin / OSGi build integration
- **JUnit 5** (Jupiter) + **AssertJ**; **Pax Exam** for OSGi container tests
- **JaCoCo** coverage; **SLF4J 2.0.16 + Logback 1.5.12** logging
- **Maven 3.9.4** via wrapper (`.mvn/wrapper/maven-wrapper.properties`)

The root `pom.xml` is the parent POM: `${revision}` version management,
dependency versions, build plugins and profiles. Root-level `logback-test.xml`
is the shared test logging configuration. CI lives in
`.github/workflows/build.yml` (build, test, deploy) with a manual
`.github/workflows/release.yml` release pipeline.

## Development environment

**Required:** Java 21 JDK (OpenJDK Zulu recommended), Maven 3.9.4+ (or `./mvnw`).

**For Eclipse IDE work:** m2e plugin, Epsilon plugin, Eclipse Modeling Tools.

**Verify setup:**
```bash
java -version    # Must be 21
./mvnw --version # Must be 3.9.4+
```

## Git workflow

- **Main branch:** `develop`; **release branch:** `master` (latest stable release)
- **Versioning:** `1.3.0-SNAPSHOT` (Maven) / `1.3.0.qualifier` (Eclipse), kept in sync by Tycho
- **Branching model:** GitFlow — `feature/JNG-xxx`, `release/X.Y.Z`, `bugfix/JNG-xxx`, `support/JNG-xxx`, `hotfix/JNG-xxx`
- **Commit convention:** every commit must reference a JIRA ticket (`JNG-xxxx`)

## Important notes

1. **Generated code in `model/src-gen/`** is produced by MWE2 and must never be
   hand-edited. Regenerate with `./mvnw -f model/pom.xml clean generate-sources`.
2. **Validation rules are written in Epsilon (`.evl`), not Java.** The entry
   point is `psm.evl`, which imports the domain-specific validators from its
   subdirectories.
3. **No Lombok in Eclipse modules** — Tycho does not support Lombok. All model
   code is EMF-generated.
4. **Dual versioning** — Maven SNAPSHOT and Eclipse qualifier versions are
   equivalent (`1.0.0-SNAPSHOT` = `1.0.0.qualifier`); Tycho replaces qualifiers
   with timestamps on CI.
5. **FQN format uses `::` as the namespace separator** — e.g.
   `Model::Package::EntityType`, with `.` for features:
   `Model::Package::Entity.attributeName`.
6. **Template override system** — generator templates support layered overrides
   via multiple URIs, with `exclude`, `replace` and `decorator` (`.override.hbs`)
   mechanisms.
7. **OSGi bundle tracking** — the `osgi` module uses the `Psm-Models` manifest
   header to auto-discover and register PSM models as OSGi services.
8. **Test models are built programmatically** — model tests construct PSM models
   in Java with the EMF builders, then validate with Epsilon. The Northwind
   model is the comprehensive reference.
9. **PSM is a downstream contract.** Changing `psm.ecore` changes what every
   consumer of ASM, the measure model and the generator engine may assume — pair
   any classifier or feature change with the matching EVL rule and its Zeta Java
   counterpart, and expect the change to be breaking until proven otherwise.

## Related documentation

- [README](README.md) — project overview and ecosystem context
- [Contributing Guide](CONTRIBUTING.md) — development setup, branching, submission guidelines
- [CI Flow](.github/CIFLOW.md) — GitHub Actions pipeline documentation
- [Generator Plugin](generator-maven-plugin/README.md) — Maven plugin configuration and template system
- [Model Operations](model/README.md) — PSM operation behaviour reference

<!-- dox-doctrine -->
## Documentation Update Protocol (WRITE discipline)

Per-directory `AGENTS.md` files form a tree. Each directory `AGENTS.md` is the
per-file record for the files in that directory. This module-root `AGENTS.md`
holds doctrine + architecture pointers only — never a per-file index.

**Keep the root lean.** This file loads into every agent turn — every byte costs
tokens on every turn. A verbose root file buries the rules the model must follow
(signal dilution) and measurably degrades adherence; a lean file keeps doctrine
salient. Default assumption: your update does NOT belong in the root — route it
by the table below.

**Route every doc update by kind:**

| Kind of update | Goes in |
|---|---|
| New file in a directory, or its per-file detail / change history | Nearest directory `AGENTS.md`. Add a `` | `<basename>` | <purpose> | `` row, path-alphabetical. |
| Data flow, protocol, architecture rationale | `docs/architecture.md` or a `docs/<topic>.md` |
| End-user / developer setup | `README.md` |
| Cross-cutting rule every agent needs every turn (rare) | this module-root `AGENTS.md` |

**Read before editing (chain walk).** Before editing a file, read the nearest
`AGENTS.md` chain root→leaf so you know the file's recorded purpose, contracts,
and change history. Do not edit blind.

**Update after editing (closeout pass).** After changing a file, update its row
in the nearest directory `AGENTS.md`: find the file's row, update its purpose in
place; if absent, add it in path-alphabetical order. New directory → scaffold
its `AGENTS.md`. One row per file. The purpose carries a one-line summary, key
exported symbols, contracts/invariants, and `See change: <id>` history.

**Row style (caveman).** Short declarative fragments. Drop articles. Subject →
verb → object, present tense. One fact per row. Prefer concrete tokens (paths,
symbols, env vars) over prose. Keep identifiers verbatim.

**Size rule — split an over-large directory `AGENTS.md` file-based.** pi
auto-injects a directory `AGENTS.md` on every turn when cwd sits at/below it, so
an over-large directory `AGENTS.md` is not supported. Split it file-based: a row
exceeding the length threshold promotes to a per-file `<File>.AGENTS.md`
sidecar carrying that file's full detail (including every `See change:`). The
sidecar is pull-only — its name is not `AGENTS.md`, so pi never auto-injects it
— yet it stays search-indexed (`agents` doc_type). The directory `AGENTS.md`
keeps a one-line summary plus a `→ see `<File>.AGENTS.md`` pointer. Rows within
the threshold stay verbatim (lossless).

## Finding docs (READ discipline)

`kb_*` tools are faster and cheaper than raw search — they return a one-line
purpose + key exports per file, not raw bytes. **This fires on the ACTION, not
the intent** — before you `grep`/`rg` for a symbol, `cat`/read a file to learn
what it does, or chase an import, the kb call goes first. It fires **even
mid-task when you already know the file**; knowing the file does not exempt you.
When your reflex is the left column, run the right column instead:

| You're about to… | Do this FIRST instead |
|---|---|
| `grep -rn "SymbolName" src/` — find where a fn / type / const lives | `kb_search --doc-type agents "SymbolName"` — tree indexes key exports per file |
| `grep -rn "feature\|topic" src/` — how does X work / where's X handled | `kb_search "feature topic"` |
| `cat` / read a file just to learn its purpose before editing | `kb agents <path>` — one-line purpose + exports + change history |
| chase imports / callers across files | `kb_neighbors <path\|heading>` |
| read one doc section in full | `kb_get <path> <section>` |

**Fall-through (explicit):** if the kb call returns nothing relevant, `rg` /
source read is allowed — then add the missing directory `AGENTS.md` row per the
WRITE discipline. kb does NOT replace grep; it goes first.


## Design

## Context

The largest and riskiest step of the Java 25 work. It is done on Java 21, so that it can be released and used on its own.

## Goals / Non-Goals

**Goals:** the same application behaviour on Karaf 4.5, proven by the same tests.
**Non-Goals:** supporting `javax` and `jakarta` applications in one container.

## Decisions

**D1 One coordinated branch.** All modules move on one feature branch in rank order. Merging half of it would leave `develop` without a working platform. Pull requests merge upstream first, in one session.

**D2 Mechanical conversion first.** One commit per module contains only the scripted package change. Manual fixes follow in separate commits, so that reviewers can skip the first one. The script is `convert-jakarta.py`. Run on all 39 modules on 2026-12-30 it left two places for a manual change, and a second run changed nothing. It also removes the CXF features from `test-features.xml`: the tests of the model modules install them without need, and do not start on Karaf 4.5 with them.

**D3 Convert three APIs only.** `javax.ws.rs`, `javax.servlet` and `javax.xml.bind` become `jakarta`. The trial ran with everything else on `javax`: `annotation`, `inject`, `mail`, `json`, `validation`, `transaction`. OSGi `Import-Package` ranges, SCR descriptors, `feature.xml` files, templates (`*.hbs`) and string literals are converted too.

**D4 Old JAXB for libraries.** A library that needs `javax.xml.bind` gets it from the ServiceMix bundles, as in the trial. docx4j is the known open case (finding F13).

**D5 No maintenance of the old line.** Decided by Robert Csakany on 2026-12-30: no support for the old Karaf, so there are no maintenance branches. Published `javax` releases stay available, but get no fixes. Because of that, `develop` must stay releasable until all pull requests are ready: they are merged together, and the last release before the merge is named in the migration guide. The 18 modules whose published result changes get the next major version. The 20 script-only modules and `judo-meta-jsl` change only their tests and keep their version, because a new major version of a model would force everything that uses it to be rebuilt.

**D6 JNG-6488 step 3 comes first.** Guice 6 and Guava 33 change the same Karaf features. JNG-6488 is done.

**D7 One variant.** Only the Jakarta variant is published, no `javax` twin per release. `guice-cxf` and `guice-jetty` move to CXF 4 and Jetty 12 together with the rest, coordinated with `standalone-guice-runtime`, which is developed at the same time.

**D9 What the script alone is enough for.** Tried on JDK 21 with the published versions of the other modules: 20 modules build and pass their tests after the script. In 17 of them the log confirms Karaf 4.5.1. `judo-meta-query` and `mapper` pass, but keep no Karaf log. `judo-rdbms-schema` has no test in Karaf. `osgi-email`, `judo-tatami` and `judo-meta-jsl` need more, see their module tasks.

**D10 CXF features belong to `karaf-features`.** All other feature files for third-party libraries are there. The repository is `mvn:hu.blackbelt.karaf.features/apache-cxf-features/${karaf-features-version}/xml/features`; it replaces `mvn:org.apache.cxf.karaf/apache-cxf/...` and needs `jackson-features` next to it. The feature names stay the same, but only the ones JUDO uses exist.

**D11 Branch versions.** The local build uses the snapshots of the other modules, but CI uses the versions in `pom.xml`. After each group of ranks, the `<name>-version` properties of the next modules are set to the versions published from this branch (`..._feature_JNG_6548_Karaf45Jakarta`). Otherwise their CI runs with the old `develop` versions and fails. The release after the merge replaces them.

**D8 Known start problem.** Starts of Northwind sometimes stall, also on Karaf 4.4 (JNG-6526). A stalled start is repeated and counted, not treated as a failure of this change.

## Risks / Trade-offs

- Spring stays on 5.3, which gets no free updates any more. Spring 6 needs Jakarta transactions, but Pax TransX is still `javax`.
- PostgreSQL, the reference projects, frontends and performance were not part of the trial.
- Missing `Import-Package` changes only show at runtime. Integration tests must start every feature, not only compile.
- 39 modules on one branch drift from `develop`. The branch should be short-lived.

## Batch run

JDK 21. Expect stops: this change is not mechanical everywhere.

