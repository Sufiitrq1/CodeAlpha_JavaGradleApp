# CodeAlpha DevOps Internship — Task 3: Java Application using Gradle

## Overview
A small Java CLI Unit Converter built and managed with Gradle — demonstrates
dependency management, unit testing, and CI/CD integration. Built as part of
the CodeAlpha DevOps Internship (Task 3).

## Objectives (from task brief)
- Automate Java project builds using Gradle
- Manage dependencies efficiently in the Java app
- Integrate CI/CD pipelines for continuous delivery
- Streamline build and deployment processes
- Understand core DevOps principles in Java development

## Stack
Java 21, Gradle 9.6.0, JUnit 5 (Jupiter), Apache Commons Lang3, GitHub Actions

## Project structure
CodeAlpha_JavaGradleApp/
+-- app/
¦   +-- build.gradle
¦   +-- src/
¦       +-- main/java/com/codealpha/converter/
¦       ¦   +-- App.java
¦       ¦   +-- UnitConverter.java
¦       +-- test/java/com/codealpha/converter/
¦           +-- UnitConverterTest.java
+-- .github/workflows/gradle.yml
+-- README.md
## Build, test, run

```bash
./gradlew build                          # compile, test, package
./gradlew test                           # run tests only
./gradlew run --args="km-to-miles 10"    # 10.00 km = 6.21 miles
./gradlew run --args="c-to-f 0"          # 0.00 C = 32.00 F
```

## Dependency management
Uses Apache Commons Lang3 as a real external dependency (`build.gradle`),
resolved automatically by Gradle from Maven Central — demonstrates dependency
management beyond just the JDK standard library.

## CI/CD
`.github/workflows/gradle.yml` runs `./gradlew build` automatically on every
push and pull request via GitHub Actions, using JDK 21 (Temurin).

## Testing
JUnit 5 tests cover both conversion functions:
- `kmToMiles` — verified against a known conversion value
- `celsiusToFahrenheit` — verified at the freezing point (0°C = 32°F)

## Troubleshooting notes
While scaffolding this project, file contents got crossed between `App.java`,
`UnitConverter.java`, and the test class during manual editing in VS Code —
each file briefly held the wrong class. Diagnosed by reading each file's
actual content directly (`Get-Content`) rather than trusting the editor state,
and resolved by rewriting each file's content explicitly via PowerShell
heredocs to guarantee what was on disk matched what was intended.

## Author
Muhammad Sufiyan Tariq
[GitHub](https://github.com/Sufiitrq1) · [LinkedIn](https://linkedin.com/in/sufiyan-tariq-092853253)

CodeAlpha DevOps Internship — Task 3
