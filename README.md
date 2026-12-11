# JOpt.TourOptimizer: Java examples

<a href="https://www.dna-evolutions.com/"><img src="https://www.dna-evolutions.com/images/dna_logo.png" width="200" title="DNA Evolutions" alt="DNA Evolutions"></a>

A Maven project with Java examples for JOpt.TourOptimizer by DNA Evolutions. JOpt runs a construction algorithm, simulated annealing and genetic evolution one after the other. Open the project in your IDE, or start the browser sandbox in Docker.

- **Documentation hub:** [dna-evolutions.com/docs/getting-started/home/introduction](https://www.dna-evolutions.com/docs/getting-started/home/introduction)
- **Special features:** [dna-evolutions.com/docs/learn-and-explore/special/special_features](https://www.dna-evolutions.com/docs/learn-and-explore/special/special_features)
- **Interactive API:** [dna-evolutions.com/api](https://www.dna-evolutions.com/api/)
- **JavaDocs:** [www.dna-evolutions.com/javadoc](https://www.dna-evolutions.com/javadoc/)
- **Maven repository:** [repo.dna-evolutions.com/releases](https://repo.dna-evolutions.com/releases)

---

## Contents

- [What is JOpt](#what-is-jopt)
- [Example categories](#example-categories)
- [Recommended learning path](#recommended-learning-path)
- [Advanced examples](#advanced-examples)
- [Expert examples](#expert-examples)
- [RESTful examples](#restful-examples)
- [Feature selection guide](#feature-selection-guide)
- [Getting started](#getting-started)
- [Java 17 or Java 25](#java-17-or-java-25)
- [Browser sandbox (Docker)](#browser-sandbox-docker)
- [Clone and run locally](#clone-and-run-locally)
- [Add JOpt as a Maven dependency](#add-jopt-as-a-maven-dependency)
- [Non-Maven build tools](#non-maven-build-tools)
- [Java 8 legacy support](#java-8-legacy-support)
- [.NET legacy support](#net-legacy-support)
- [Requirements by scenario](#requirements-by-scenario)
- [Further links](#further-links)
- [Contact](#contact)
- [Agreement](#agreement)

---

## What is JOpt

JOpt is a Java library for tour optimization under constraints: time windows, skills, mandatory visits, multi-day planning, load capacities and zone restrictions.

The introduction video on YouTube:

<a href="https://www.youtube.com/watch?v=U4mDQGnZGZs"><img src="https://www.dna-evolutions.com/images/docs/home/jopt_intro_prev.gif" width="600"
title="Introduction to JOpt" alt="Introduction to JOpt"></a>

> The TourOptimizer REST API uses the same snapshot schema as the Java library. The features that are part of the published API schema can be used from any client: Java, TypeScript, Python, C#, or any language with an OpenAPI code generator. The [interactive API](https://www.dna-evolutions.com/api/) shows the schema.

---

## Example categories

The examples are grouped by level. Each level has a README, and each example has a .md page beside its source.

| Category | Description | Link |
|---|---|---|
| **Basic** | First optimizations, nodes, resources, time windows, I/O, result reading, licensing | [Basic examples](https://github.com/DNA-Evolutions/Java-TourOptimizer-Examples/tree/j25/src/main/java/com/dna/jopt/touroptimizer/java/examples/basic) |
| **Advanced** | Constraints, conditions, relations, PND, clustering, zones, overnight, FlexTime, CO2 | [Advanced examples](https://github.com/DNA-Evolutions/Java-TourOptimizer-Examples/tree/j25/src/main/java/com/dna/jopt/touroptimizer/java/examples/advanced) |
| **Expert** | Custom assessors, optimization schemes, performance mode, warm-start, exception handling | [Expert examples](https://github.com/DNA-Evolutions/Java-TourOptimizer-Examples/tree/j25/src/main/java/com/dna/jopt/touroptimizer/java/examples/expert) |
| **RESTful** | Bridge between the Java SDK and the REST API: serialize problems to JSON, run JSON payloads locally | [RESTful examples](https://github.com/DNA-Evolutions/Java-TourOptimizer-Examples/tree/j25/src/main/java/com/dna/jopt/touroptimizer/java/examples/restful) |

---

## Recommended learning path

If you are new to JOpt, follow this progression through the Basic examples first, then branch into the Advanced or Expert sections as needed.

### Basic

1. **Read the Basic elements tutorial**: [Basic elements](https://www.dna-evolutions.com/docs/getting-started/tutorials/basic-elements)
2. **Run the first optimization**: [`firstoptimization_01/FirstOptimizationExample.java`](https://github.com/DNA-Evolutions/Java-TourOptimizer-Examples/blob/j25/src/main/java/com/dna/jopt/touroptimizer/java/examples/basic/firstoptimization_01/FirstOptimizationExample.java), [Tutorial](https://www.dna-evolutions.com/docs/getting-started/tutorials/first-optimization)
3. **Adopt a production execution pattern**: [`recommendedimplementation_02`](https://github.com/DNA-Evolutions/Java-TourOptimizer-Examples/tree/j25/src/main/java/com/dna/jopt/touroptimizer/java/examples/basic/recommendedimplementation_02) (the recommended run pattern, a synchronous run and the legacy callback methods)
4. **Persist and resume optimizations**: [`io_03`](https://github.com/DNA-Evolutions/Java-TourOptimizer-Examples/tree/j25/src/main/java/com/dna/jopt/touroptimizer/java/examples/basic/io_03) (JSON/JSON.BZ2 save, load, checkpoint during run, KML export)
5. **Provide your own distances and travel times**: [`connection_04`](https://github.com/DNA-Evolutions/Java-TourOptimizer-Examples/tree/j25/src/main/java/com/dna/jopt/touroptimizer/java/examples/basic/connection_04) (directed edges, partial matrices, locationId, backup connector)
6. **Read and analyse results**: [`readoutresult_05`](https://github.com/DNA-Evolutions/Java-TourOptimizer-Examples/tree/j25/src/main/java/com/dna/jopt/touroptimizer/java/examples/basic/readoutresult_05) (routes, stop sequences, costs, violations)
7. **Model non-geographic work items**: [`eventnode_06`](https://github.com/DNA-Evolutions/Java-TourOptimizer-Examples/tree/j25/src/main/java/com/dna/jopt/touroptimizer/java/examples/basic/eventnode_06) (tasks without locations, such as calls and meetings)
8. **Model hard SLA constraints**: [`pillar_07`](https://github.com/DNA-Evolutions/Java-TourOptimizer-Examples/tree/j25/src/main/java/com/dna/jopt/touroptimizer/java/examples/basic/pillar_07) (Pillar and Captured nodes; nodes flow around pillars by architecture, not by cost)
9. **Set up licensing**: [`setlicense_08`](https://github.com/DNA-Evolutions/Java-TourOptimizer-Examples/tree/j25/src/main/java/com/dna/jopt/touroptimizer/java/examples/basic/setlicense_08) (a signed JSON license, from a file or as text)

---

## Advanced examples

The [Advanced examples](https://github.com/DNA-Evolutions/Java-TourOptimizer-Examples/tree/j25/src/main/java/com/dna/jopt/touroptimizer/java/examples/advanced) cover resource-to-node conditions and skills, pickup and delivery (including fuzzy loads, timed transport, and production planning), node relations (same route, same resource, relative time windows), territory management via ZoneCodes and ZoneCrossing, clustering-based construction for large instances, AutoFilter for infeasible node removal, FlexTime, overnight stay and CO2 emission optimization.

For a full feature overview including decision guidance on when to use each capability, see the [Special features overview](https://www.dna-evolutions.com/docs/learn-and-explore/special/special_features).

---

## Expert examples

The [Expert examples](https://github.com/DNA-Evolutions/Java-TourOptimizer-Examples/tree/j25/src/main/java/com/dna/jopt/touroptimizer/java/examples/expert) change how the optimizer works. Topics include: injecting custom business rules via the Open Assessor (route-level and node-level), selecting and configuring the algorithm pipeline explicitly, performance mode for large-scale instances, warm-start from an existing plan, custom convergence criteria, deterministic uncaught exception handling for production deployments, result comparison and plan-delta analysis, and deep progress telemetry.

> A rule that must always hold belongs in a structural feature or an Open Assessor hard rule. Penalty weights are for preferences inside the feasible space.

For additional context see the [Special features overview](https://www.dna-evolutions.com/docs/learn-and-explore/special/special_features) and the [Optimization properties reference](https://www.dna-evolutions.com/docs/learn-and-explore/feature-guides/optimization_properties).

---

## RESTful examples

The [RESTful examples](https://github.com/DNA-Evolutions/Java-TourOptimizer-Examples/tree/j25/src/main/java/com/dna/jopt/touroptimizer/java/examples/restful) bridge the Java SDK and the TourOptimizer REST API. They cover both directions of the serialization round-trip: building a problem in Java and serializing it to a REST-compatible JSON payload (with or without a pre-computed solution for warm-start workflows), and loading a REST JSON payload to run it locally with the Java core library without a server. These patterns are useful for debugging, hybrid pre-solver architectures, integration testing, and CI/CD test fixtures.

For more context on the REST API itself see the [Docker REST TourOptimizer repository](https://github.com/DNA-Evolutions/Docker-REST-TourOptimizer) and the [interactive API documentation](https://www.dna-evolutions.com/api/).

---

## Feature selection guide

Decision rules by problem:

**If the run takes too long:**
Start with **AutoFilter** to remove infeasible nodes early and **Performance Mode** for large-scale presets. For very large instances, evaluate **Clustering construction** for a better starting solution.

**If you need strong business rules:**
Use **Relations** to couple nodes across route, resource, or time. Use **ZoneCodes** for territories (hard or soft) and **ZoneCrossing** to discourage expensive boundary crossings. Use **Pillar/Captured nodes** for contractual SLA hard constraints that must be satisfied by architecture.

**If feasibility depends on the load:**
Use **Pickup and Delivery (PND)** when feasibility depends on load state: underload, overload, timed transport, or production planning.

**If you need customer-specific business logic:**
Use the **Open Assessor** at route or node level. Wire custom restrictions via an optimization scheme. Start with one rule, validate it, then add more.

**If you need multi-day planning:**
Use **Overnight Stay** for resources that stay out overnight, combined with **Relations** and **ZoneCodes** for territory continuity across days.

**If you need explainability:**
Use the **Compare results** tool for plan-delta analysis and the **Open Assessor** to expose domain-specific cost contributions with named reasons.

---

## Getting started

Three ways to start:

1. **[Browser sandbox](#browser-sandbox-docker)**: a browser IDE in a Docker container, no local Java setup needed.
2. **[Clone locally](#clone-and-run-locally)**: import as a Maven project in your IDE.
3. **[Add as dependency](#add-jopt-as-a-maven-dependency)**: integrate JOpt into your own project.

---

## Java 17 or Java 25

The examples come in two branches. Pick the one that matches your JDK:

| Branch | JOpt core | JDK | License in the examples |
|---|---|---|---|
| `master` | `7.5.3-rc11-j17` | 17 | the signed public evaluation license (up to 20 elements, valid until 2028-12-31) |
| `j25` | `8.0.0-rc4-j25` | 25 | the signed public evaluation license (up to 20 elements, valid until 2028-12-31) |

Both branches read signed licenses (scheme `jopt-ed25519-v1`): the Java 17 line from core 7.5.3-rc11-j17 on, and JOpt 8.0 on Java 25. The same license file works with both. On Java 17 the older license format still works, but it is deprecated and will not be extended.

The `j25` branch runs the JOpt 8.0 line: Java 25, Jackson 3 (`tools.jackson`) and signed licenses. To clone it:

```bash
git clone --branch j25 https://github.com/DNA-Evolutions/Java-TourOptimizer-Examples.git
```

The browser sandbox comes in both versions, see [Browser sandbox (Docker)](#browser-sandbox-docker).

---

## Browser sandbox (Docker)

The sandbox is a browser-based IDE ([code-server](https://github.com/cdr/code-server) / Visual Studio Code) with Java, Maven and the examples pre-installed. No local Java or IDE setup required.

**Docker Hub:** [`dnaevolutions/jopt_example_server`](https://hub.docker.com/r/dnaevolutions/jopt_example_server) in two versions:

| Tag | Java | Branch it clones | JOpt core |
|---|---|---|---|
| `latest` (also `2.0-j25`) | 25 | `j25` | `8.0.0-rc4-j25` |
| `1.6` | 17 | `master` | `7.5.3-rc11-j17` |

Preview (click to enlarge):

<a href="https://www.dna-evolutions.com/images/docs/home/coderserver.png"><img src="https://www.dna-evolutions.com/images/docs/home/coderserver.png" width="85%"
title="JOpt Example Sandbox" alt="JOpt Example Sandbox"></a>

### Start the sandbox

Start one of the two versions. Both use port 8042, so only one can run at a time.

Java 25:

```bash
docker run -it -d \
  --name jopt-examples \
  -p 127.0.0.1:8042:8080 \
  -v "$PWD/:/home/coder/project" \
  dnaevolutions/jopt_example_server:latest
```

Java 17:

```bash
docker run -it -d \
  --name jopt-examples-j17 \
  -p 127.0.0.1:8042:8080 \
  -v "$PWD/:/home/coder/project" \
  dnaevolutions/jopt_example_server:1.6
```

The `-v` flag mounts your current directory into the container so your changes survive restarts. On the first launch the sandbox clones the branch of its tag (`j25` for `latest`, `master` for `1.6`). On subsequent launches the existing files are preserved.

In Git Bash on Windows, put `MSYS_NO_PATHCONV=1` in front of the command (`MSYS_NO_PATHCONV=1 docker run -it -d ...`). Without it, Git Bash rewrites the container path of the `-v` mount and the mount fails.

Use a separate folder for each version, because the sandbox skips the clone when the folder already holds the examples.

### Open the sandbox

Navigate to [http://localhost:8042](http://localhost:8042) and log in with:

```text
jopt
```

On the first run, Maven downloads the dependencies. A [tutorial video](https://www.youtube.com/watch?v=Jk9ONloaNlk) walks through the sandbox.

For additional sandbox variants (REST client sandbox, Python sandbox, C# sandbox) and a full comparison table, see the [JOpt Sandboxes guide](https://www.dna-evolutions.com/docs/learn-and-explore/feature-guides/jopt-sandboxes) and the [sandbox section of the Docker REST TourOptimizer README](https://github.com/DNA-Evolutions/Docker-REST-TourOptimizer#docker-sandboxes-browser-based-evaluation).

---

## Clone and run locally

### Steps

```bash
git clone --branch j25 https://github.com/DNA-Evolutions/Java-TourOptimizer-Examples.git
```

Import the project as a Maven project in your IDE and run the `main` method of any example class. Each example is self-contained: it sets up its own optimization input and prints the result to the console.

### Before you run all examples

- **License:** the examples set the signed public evaluation license through `ExampleLicenseHelper`, which reads `src/main/resources/jopt-public-evaluation-2028.json` from the class path; it allows up to 20 elements (nodes, resources and pillars together) and is valid until 2028-12-31. Without a license, JOpt allows up to 10 elements. The extended free license comes with a free sign-up on the DNA Evolutions website; it is a signed license like the others, and its limits come with the license (see [Extended free license](#extended-free-license)). For a larger evaluation, ask DNA Evolutions for an evaluation license (see [Larger evaluations](#larger-evaluations)). Some examples need more than the public evaluation license: the clustering examples in `advanced/clustering`, `PerformanceModeBigOptiExample` and `CustomRouteLevelOddNumberOfElementsRestrictionExample`. `ExampleLicenseHelper` uses your license file instead when it exists at `src/main/resources/license/YOUR_LICENSE.json` (see [Your own license](#your-own-license-branch-j25-jopt-80)).
- **Order in `basic/io_03`:** the loaders that read `myopti.json.bz2` (`LoadOptimizationFromJsonExample`, `LoadOptimizationToFreshRunExample`, `LoadOptimizationFromJsonAndReassignNodes`, `LoadOptimizationFromJsonAndReassignPillar`) and `CreateCustomSolutionFromJSONExample` need that file in the working directory. Run `SaveOptimizationToJsonExample` first.
- **Errors on purpose:** some examples throw an exception on purpose to show error handling: `CapacityCheckExample` and the examples in `expert/uncaughtexception`.

### Your own license (branch j25, JOpt 8.0)

JOpt 8.0 accepts only signed licenses (scheme `jopt-ed25519-v1`), given as JSON text. Save your license as `src/main/resources/license/YOUR_LICENSE.json`. When that file exists, `ExampleLicenseHelper` sets it with `setLicenseJSON(File)`; otherwise it sets the public evaluation license. In your own code, pass the license as a file with `opti.setLicenseJSON(new File("..."))` (UTF-8) or as text with `opti.setLicenseJSON(json)`. JOpt 8.0 refuses licenses of the old form (`.jli` files, license keys) at the start of a run with `LEGACY_SCHEME`, so ask DNA Evolutions for a signed license. Git ignores the file (`*.json` in `.gitignore`), so your license stays local.

### Code formatter profile

An Eclipse formatter profile for the examples is in `formatter/jopt-examples-formatter.xml` (profile name `JOptExamples`). It indents with 2 spaces per block level and 4 for a continuation line, wraps lines at 100 columns, keeps existing line breaks and comments, and leaves code between `@formatter:off` and `@formatter:on` as written.

To use it in Eclipse:

1. Open **Window > Preferences > Java > Code Style > Formatter**.
2. Click **Import...** and select `formatter/jopt-examples-formatter.xml` in the cloned repository.
3. Check that `JOptExamples` is the active profile and click **Apply and Close**.

### Eclipse: "Connection pool shut down" during Maven > Update Project

With the Maven support of current Eclipse versions (m2e 2.x), the download
of the JOpt core jar can fail with "Could not transfer artifact ...
Connection pool shut down" (m2e issue
https://github.com/eclipse-m2e/m2e-core/issues/1949). If this happens,
switch Maven to the classic Wagon transport:

- For all projects: add this line below -vmargs in eclipse.ini
  (SpringToolsForEclipse.ini in Spring Tools) and restart Eclipse:

      -Dmaven.resolver.transport=wagon

- For this project only: create the file .mvn/maven.config in the project
  folder with the same line.

Then run Maven > Update Project (Alt+F5) with "Force Update of
Snapshots/Releases" checked. The transports are described in
https://maven.apache.org/guides/mini/guide-resolver-transport.html.

---

## Add JOpt as a Maven dependency

### Repository

Add the DNA Evolutions Maven repository to your `pom.xml`. The repository is public and needs no login:

```xml
<repository>
    <id>dna-releases</id>
    <url>https://repo.dna-evolutions.com/releases</url>
</repository>
```

See the [official Maven documentation](https://maven.apache.org/guides/introduction/introduction-to-repositories.html) for help with repository configuration.

### Core library

**Always use the latest version. If a release candidate (`rc`) is available, prefer it over the stable release.**

```xml
<!-- Java 17 line, stable -->
<dependency>
  <groupId>jopt</groupId>
  <artifactId>jopt.core.pg</artifactId>
  <version>7.5.3-j17</version>
  <classifier>shaded</classifier>
</dependency>
```

```xml
<!-- Java 25 line, latest release candidate (recommended) -->
<dependency>
  <groupId>jopt</groupId>
  <artifactId>jopt.core.pg</artifactId>
  <version>8.0.0-rc4-j25</version>
  <classifier>shaded</classifier>
</dependency>
```

### JavaDocs

```xml
<!-- Java 17 line, stable -->
<dependency>
  <groupId>jopt</groupId>
  <artifactId>jopt.core.pg</artifactId>
  <version>7.5.3-j17</version>
  <classifier>javadoc</classifier>
</dependency>
```

```xml
<!-- Java 25 line, latest release candidate -->
<dependency>
  <groupId>jopt</groupId>
  <artifactId>jopt.core.pg</artifactId>
  <version>8.0.0-rc4-j25</version>
  <classifier>javadoc</classifier>
</dependency>
```

The JavaDocs are also available online as a [browsable reference](https://www.dna-evolutions.com/javadoc/).

### Direct download

- [Shaded JAR (8.0.0-rc4-j25)](https://repo.dna-evolutions.com/releases/jopt/jopt.core.pg/8.0.0-rc4-j25/jopt.core.pg-8.0.0-rc4-j25-shaded.jar)
- [JavaDoc JAR (8.0.0-rc4-j25)](https://repo.dna-evolutions.com/releases/jopt/jopt.core.pg/8.0.0-rc4-j25/jopt.core.pg-8.0.0-rc4-j25-javadoc.jar)
- [All versions](https://repo.dna-evolutions.com/releases/jopt/jopt.core.pg/): one folder per version with its jars

### Snapshots (customers with a token)

Snapshot builds are only for customers with an access token. Add the snapshot repository to your `pom.xml`:

```xml
<repository>
    <id>dna-snapshots</id>
    <url>https://repo.dna-evolutions.com/snapshots</url>
    <releases>
        <enabled>false</enabled>
    </releases>
    <snapshots>
        <enabled>true</enabled>
    </snapshots>
</repository>
```

Add a server with the same id to your `~/.m2/settings.xml`, with the name and the secret of your token:

```xml
<servers>
    <server>
        <id>dna-snapshots</id>
        <username>YOUR_TOKEN_NAME</username>
        <password>YOUR_TOKEN_SECRET</password>
    </server>
</servers>
```

---

## Non-Maven build tools

JOpt is compatible with Gradle, SBT, IVY, Grape, Leiningen, and other JVM build tools. Browse the [Maven repository](https://repo.dna-evolutions.com/releases/jopt/jopt.core.pg/) for the versions and use the coordinates group `jopt`, artifact `jopt.core.pg` and classifier `shaded` in your build tool. Add the DNA Evolutions repository (`https://repo.dna-evolutions.com/releases`) to the build configuration of any tool.

---

## Java 8 legacy support

Version **7.5.2** is the last release to include a Java 8 compatible build. From version 7.5.3 onward, Java 17 is required. The 8.0 line (branch `j25`) requires Java 25.

On Java 8, use the [JOpt.TourOptimizer REST service](https://github.com/DNA-Evolutions/Docker-REST-TourOptimizer) in a container; a client in any language can be generated from its OpenAPI spec.

The Java 8 artifacts come from the same repository as above (`https://repo.dna-evolutions.com/releases`, id `dna-releases`):

```xml
<!-- Last Java 8 compatible release -->
<dependency>
  <groupId>jopt</groupId>
  <artifactId>jopt.core.pg</artifactId>
  <version>7.5.2-j8</version>
  <classifier>shaded</classifier>
</dependency>
```

```xml
<!-- JavaDocs for Java 8 release -->
<dependency>
  <groupId>jopt</groupId>
  <artifactId>jopt.core.pg</artifactId>
  <version>7.5.2-j8</version>
  <classifier>javadoc</classifier>
</dependency>
```

---

## .NET legacy support

A legacy .NET version of JOpt is available via [IKVM.NET](https://en.wikipedia.org/wiki/IKVM.NET). Version 7.5.2 is the last release to include a legacy DLL.

**IKVM.NET framework:** [ikvm-8.1.5717.0.zip](https://shared.dna-evolutions.com/legacy/net/ikvm_env/ikvm-8.1.5717.0.zip)

| Version | Download |
|---|---|
| 7.5.2 (last legacy build) | [jopt.core-7.5.2-SNAPSHOT-with-dep-pg-legacy.zip](https://shared.dna-evolutions.com/legacy/net/jopt.core-7.5.2-SNAPSHOT-with-dep-pg-legacy/jopt.core-7.5.2-SNAPSHOT-with-dep-pg-legacy.zip) |
| 7.5.1 | [jopt.core-7.5.1-SNAPSHOT-with-dep-pg-legacy.zip](https://shared.dna-evolutions.com/legacy/net/jopt.core-7.5.1-SNAPSHOT-with-dep-pg-legacy/jopt.core-7.5.1-SNAPSHOT-with-dep-pg-legacy.zip) |
| 7.5.0 | [jopt.core-7.5.0-SNAPSHOT-with-dep-pg-legacy.zip](https://shared.dna-evolutions.com/legacy/net/jopt.core-7.5.0-SNAPSHOT-with-dep-pg-legacy/jopt.core-7.5.0-SNAPSHOT-with-dep-pg-legacy.zip) |
| 7.4.9-rc4 | [jopt.core-7.4.9-rc4-SNAPSHOT-with-dep-pg-legacy.zip](https://shared.dna-evolutions.com/legacy/net/jopt.core-7.4.9-rc4-SNAPSHOT-with-dep-pg-legacy/jopt.core-7.4.9-rc4-SNAPSHOT-with-dep-pg-legacy.zip) |
| 7.4.9-rc2 | [jopt.core-7.4.9-rc2-SNAPSHOT-with-dep-pg-legacy.zip](https://shared.dna-evolutions.com/legacy/net/jopt.core-7.4.9-rc2-SNAPSHOT-with-dep-pg-legacy/jopt.core-7.4.9-rc2-SNAPSHOT-with-dep-pg-legacy.zip) |
| 7.4.8 | [jopt.core-7.4.8-with-dep-pg-legacy.zip](https://shared.dna-evolutions.com/legacy/net/jopt.core-7.4.8-with-dep-pg-legacy/jopt.core-7.4.8-with-dep-pg-legacy.zip) |
| 7.4.6 | [jopt.core.pg-7.4.6-shaded.zip](https://shared.dna-evolutions.com/legacy/net/jopt.core.pg-7.4.6-shaded/jopt.core.pg-7.4.6-shaded.zip) |

For new .NET integrations, the recommended path is to use the [JOpt.TourOptimizer REST API](https://github.com/DNA-Evolutions/Docker-REST-TourOptimizer) with a generated C# client from the OpenAPI spec.

---

## Requirements by scenario

| Scenario | Requirement |
|---|---|
| Native Java, branch `j25` | Java 25, Maven 3.6+ |
| Native Java, branch `master` | Java 17+, Maven 3.6+ |
| Native Java (Java 8 legacy) | Java 8, Maven (version 7.5.2-j8 only) |
| Browser sandbox | Docker, 2 GB RAM minimum, 2 CPU cores |
| .NET legacy | IKVM libraries, .NET 4.x framework (version 7.5.2 only) |

---

## Further links

### Repository files

- [RELEASE_NOTES.md](https://github.com/DNA-Evolutions/Java-TourOptimizer-Examples/blob/j25/RELEASE_NOTES.md): release history
- [CHANGELOG.md](https://github.com/DNA-Evolutions/Java-TourOptimizer-Examples/blob/j25/CHANGELOG.md): detailed changelog for the examples and the JOpt library
- [Docker sandboxes](https://github.com/DNA-Evolutions/Docker-REST-TourOptimizer#docker-sandboxes-browser-based-evaluation): overview of the available sandbox environments

### Documentation

- [Getting started](https://www.dna-evolutions.com/docs/getting-started)
- [Special features overview](https://www.dna-evolutions.com/docs/learn-and-explore/special/special_features)
- [Optimization properties](https://www.dna-evolutions.com/docs/learn-and-explore/feature-guides/optimization_properties)
- [Interactive API testing](https://www.dna-evolutions.com/api/)
- [JavaDocs (online)](https://www.dna-evolutions.com/javadoc/)

### Extended free license

Get an extended free license for your evaluation. It comes with a free [sign-up](https://www.dna-evolutions.com/sign-up) on the DNA Evolutions website. After sign-in, the portal page "Extended free License" holds it in two formats. The signed format works with JOpt 8.0 (Java 25) and, from core 7.5.3-rc11-j17 on, with Java 17. The older format is a deprecated fallback for older Java 17 builds only. The `j25` branch runs JOpt 8.0 and needs the signed format; it is a signed license like the others, and its limits come with the license. The [license guide: extended free license](https://www.dna-evolutions.com/docs/learn-and-explore/feature-guides/license#free-license) gives its limits.

### Larger evaluations

For an evaluation with more elements than the public evaluation license allows, [contact DNA Evolutions](https://www.dna-evolutions.com/contact). DNA Evolutions issues larger evaluation licenses on request, by hand; each is a signed license, and its limits come with the license. The [license guide: element limits](https://www.dna-evolutions.com/docs/learn-and-explore/feature-guides/license#free-license) lists the limits.

### Code and registry

- [Docker REST TourOptimizer](https://github.com/DNA-Evolutions/Docker-REST-TourOptimizer): containerised REST API
- [Maven repository](https://repo.dna-evolutions.com/releases): the JOpt releases

### Social

- [LinkedIn](https://www.linkedin.com/company/dna-evolutions/)
- [Docker Hub](https://hub.docker.com/u/dnaevolutions)
- [YouTube tutorials](https://www.youtube.com/channel/UCzfZjJLp5Rrk7U2UKsOf8Fw)
- [SourceForge](https://sourceforge.net/software/product/JOpt.TourOptimizer/)

---

## Contact

For help or questions, use the [contact form](https://www.dna-evolutions.com/contact) or write to [info@dna-evolutions.com](mailto:info@dna-evolutions.com).

---

## Agreement

For license terms and plans, visit the [DNA Evolutions website](https://www.dna-evolutions.com).

---

A product by [DNA Evolutions GmbH](https://www.dna-evolutions.com) &copy;