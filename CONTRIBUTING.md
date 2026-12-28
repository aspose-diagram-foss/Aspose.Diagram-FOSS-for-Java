# Contributing

Thank you for helping maintain Aspose.Diagram FOSS for Java.

## Before submitting

1. Attach JUnit 4 tests (in `src/test/java/org/aspose/diagram/tests/`) with
   every feature or fix.

## Code style

- Package: `org.aspose.diagram` (tests: `org.aspose.diagram.tests`) — do not
  change it
- PascalCase classes; properties as `getX()/setX()` accessors (boolean
  predicates `isX()`); private fields `m_x`
- Enums are `final class` holders with `public static final int` constants
  (UPPER_SNAKE)
- English comments/Javadoc; keep the
  `// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.` header
- Java 8 syntax; no third-party runtime dependencies (JUnit 4.13.2 test-only)

## Verification checklist

```bash
javac -encoding UTF-8 -d classes @sources.txt               # main: zero errors
javac -encoding UTF-8 -cp "classes;<junit/hamcrest>" -d test-classes @test_sources.txt
# all 9 test classes green (96 tests)
```

## Pull request process

1. Fork and create a feature branch
2. Describe the change (reference the classes/methods touched)
3. Keep main + test compilation clean and all tests green
4. Open the PR
