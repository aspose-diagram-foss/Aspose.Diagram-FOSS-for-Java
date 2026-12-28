# AGENTS.md

## Purpose

This file defines how agents should work in this checkout of
`Aspose.Diagram FOSS for Java`.

Agents must align changes to the code and assets present in this checkout and
must not invent files, folders or behavior that do not exist.

## Current Checkout Facts

Before making changes, account for the current repository state:

- main sources: `src/main/java/org/aspose/diagram/` — 809 classes in a flat
  package `org.aspose.diagram`
- test sources: `src/test/java/org/aspose/diagram/tests/` — 10 JUnit 4 classes
  (96 tests)
- resources: `src/main/resources/` (preset themes
  `Aspose.Diagram.PresetThemeN.xml` and the XML char-type table `.bin`)
- test data: `src/test/resources/testdata/` (Basic Shapes.vssx)
- build files: `pom.xml` (groupId `org.aspose`, Java 8, JUnit 4.13.2 test
  scope), `build.gradle`

Recheck these facts against the working tree before changing them.

## Source Of Truth

When changing code or docs in this checkout, use the following priority:

1. direct user instructions
2. this `AGENTS.md`
3. the current public API and behavior in `src/main/java/org/aspose/diagram/`
4. the JUnit suite in `src/test/java/org/aspose/diagram/tests/`
5. `README.md`, `pom.xml`, `build.gradle`

## Working Rules

All code changes should preserve the existing implementation constraints that
are visible in the repo:

- package stays `org.aspose.diagram` (tests: `org.aspose.diagram.tests`) —
  do not change it
- PascalCase classes; properties as `getX()/setX()` accessors (boolean
  predicates `isX()`); private fields `m_x`; package-private helpers stay
  package-private
- enums are `final class` holders with `public static final int` constants
  (UPPER_SNAKE)
- Java 8 syntax only (no `var`, no newer JDK APIs); no runtime dependencies
  beyond the JDK (JUnit 4.13.2 test scope)
- keep load/save support for the VSDX family (file and stream) intact
- comments/Javadoc in English
- resource names use the `Aspose.Diagram.*` prefix; they are classpath
  resource names — do not rename them

When editing existing files:

- read the surrounding code first and follow the local style
- do not revert unrelated work already present in the worktree
- avoid broad refactors unless they are required for the requested change

## Implementation Workflow

For feature work or bug fixes:

1. inspect the relevant types in `src/main/java/org/aspose/diagram/`
2. inspect the matching JUnit tests in `src/test/java/org/aspose/diagram/tests/`
3. implement the change in the model, load path or save path together
4. verify: main compile + test compile + run the affected JUnit class(es)
5. update `README.md`/`CHANGELOG.md` when user-facing behavior changes

State exactly what was verified and what was not.

## Repository Map

Use the current layout as the implementation map:

- `src/main/java/org/aspose/diagram/`: flat package — model classes,
  `XxxMapperVsdx` XML load mappers, `ExpXxx` writers, string-table constants,
  compat types (`Stream`, `DateTime`, `Color`, `PointF`)
- `src/main/resources/`: preset themes and char table loaded via the
  classpath
- `src/test/java/org/aspose/diagram/tests/`: JUnit 4 suite
- `src/test/resources/testdata/`: sample stencil files
- `pom.xml` / `build.gradle` : build configuration

## Build And Verification

Run from `Java/`. The verified command forms on this machine are:

```bash
# main sources — zero errors is the bar
javac -encoding UTF-8 -d classes @sources.txt

# tests (JUnit + Hamcrest on the classpath)
javac -encoding UTF-8 -cp "classes;C:/Users/wnshe/.m2/repository/junit/junit/4.13.2/junit-4.13.2.jar;C:/Users/wnshe/.m2/repository/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar" -d test-classes @test_sources.txt

# run one test class (classpath must include src/main/resources)
java -cp "classes;test-classes;src/main/resources;C:/Users/wnshe/.m2/repository/junit/junit/4.13.2/junit-4.13.2.jar;C:/Users/wnshe/.m2/repository/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar" org.junit.runner.JUnitCore org.aspose.diagram.tests.DiagramLevelTests
```

Machine gotchas:

- use literal (non-variable) classpaths; Git Bash/MSYS path conversion can
  mangle variable-expanded `-cp` values ("class not found")
- if `java -cp` still fails, prefix the command with
  `MSYS2_ARG_CONV_EXCL='*'` or run it from cmd.exe
- `| tail` pipelines occasionally swallow java output — redirect to a file
  instead
- run all 9 test classes (96 tests) before declaring a change done

For documentation-only changes, check the referenced paths, commands and
diff; a rebuild is not required unless the change raises a build concern.

## Documentation Rules

When updating docs:

- describe only behavior that exists in this checkout
- all documentation is in English
- when behavior changes, update `README.md`/`CHANGELOG.md`

## Anti-Patterns

Do not:

- change the package name without an explicit user instruction
- add modern Java syntax (the library targets Java 8)
- rename the `Aspose.Diagram.*` classpath resources
- claim tests were updated when they were not run

## Expected Output Style

Agents should produce work that is:

- accurate to the current checkout
- small and explicit
- compatible with the existing API shape
- straightforward to verify with the javac/JUnit commands above
- clear about validation limits
