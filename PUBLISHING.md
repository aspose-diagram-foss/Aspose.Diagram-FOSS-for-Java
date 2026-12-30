# Publishing Aspose.Diagram FOSS for Java to Maven Central

Coordinates: `org.aspose:aspose-diagram-foss:26.12.0` (the version is set in `pom.xml`; `README.md` and `CHANGELOG.md` also state it and must be updated for each release).

## Build

```
mvn -B clean verify -Dgpg.skip=true
```

`-Dgpg.skip=true` builds without signing. The pom signs the jars at `verify` with the Aspose FOSS release key, which only
the release workflow holds; without that flag the build stops with `No secret key`.

The build compiles the tests in `src/test/java` and runs them. A failing test fails the build, and the
release workflow runs the same tests before anything is deployed.

## What is inside the jar

The jar contains this repository's compiled classes only (compiled for Java 1.8). It bundles no third-party library.

## GitHub Release

Each release also attaches the deployed jar, the sources and javadoc jars, their `.asc` signatures
and a `SHA256SUMS` file to the GitHub Release. Maven Central is the source of truth; the attached files are a
convenience copy of the same build.

## Runtime dependencies

None. The library needs only the JDK.

On Java 16 and later, start the JVM with `--add-opens java.base/java.lang=ALL-UNNAMED` before creating or copying shapes; the release is built and tested on Java 8. Loading does not disable XML external entities, so open only files you trust. See the project README and the aspose.org documentation for the known limitations.

A release tag must point at a commit that is already on the default branch; the workflow refuses any other tag and then builds exactly the commit it checked. That guards against mistakes, not against someone who can push to this repository: restrict who can create `v*` tags with a tag ruleset if that matters to you.

The release job runs in the GitHub Environment `maven-central`. The signing key and the Sonatype token are secrets of that Environment (not repository secrets), and the Environment requires a reviewer's approval before the job starts, so a workflow run on any other branch cannot read them and nothing is published without an approval.
