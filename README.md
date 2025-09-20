# SOLID Principles — Java Examples

This module demonstrates the SOLID principles in Java using small, runnable examples organized by package. It is part of the "dev-software-architectures-and-design-patterns" learning repository.

## Overview
- Single Responsibility Principle (SRP)
- Open/Closed Principle (OCP)
- Interface Segregation Principle (ISP)
- Dependency Inversion Principle (DIP)

Each principle has a dedicated package with an `Exercise` class containing a `main` method you can run from the command line or an IDE.

## Tech Stack
- Language: Java 17
- Build tool / package manager: Apache Maven (pom.xml)
- Test framework: None present yet (see TODO)

## Requirements
- Java Development Kit (JDK) 17
- Maven 3.8+ (or a version compatible with your environment)

Verify your tooling:
- `java -version` should report Java 17
- `mvn -version` should be installed and available

## Getting Started

1) Clean and compile the code
    ```
    mvn clean compile
    ```

2) Run any of the available entry points using the compiled classes on the classpath:
    ```
    # Generic form
    java -cp target/classes <fully.qualified.ClassName>
    
    # Examples
    java -cp target/classes com.learn2code.Main
    java -cp target/classes com.learn2code.singleresponsibility.Exercise
    java -cp target/classes com.learn2code.openclosed.Exercise
    java -cp target/classes com.learn2code.interfacesegregation.Exercise
    java -cp target/classes com.learn2code.dependencyinversion.Exercise
    ```

Notes:
- The project does not currently include a Maven exec or shade plugin. Running examples is done directly with `java -cp target/classes ...` after `mvn compile`.
- You can also run individual classes from your IDE (e.g., IntelliJ IDEA) using the gutter run icons.

## Project Structure
- `pom.xml` — Maven build descriptor (Java 17 source/target)
- `src/main/java/com/learn2code/Main.java` — Simple hello-world starter
- `src/main/java/com/learn2code/singleresponsibility/` — SRP example with `Exercise`
- `src/main/java/com/learn2code/openclosed/` — OCP example with `Exercise`, `ISortingAlgorithm`, and implementations (`MergeSort`, `SelectionSort`, `InsertionSort`), processed via `SorterProcessor`
- `src/main/java/com/learn2code/interfacesegregation/` — ISP example with `Exercise` and role-specific interfaces/classes (`IEmployee`, `IManagement`, `ISeniorManagement`, `IExecutive`, `CEO`, `Manager`, `Worker`)
- `src/main/java/com/learn2code/dependencyinversion/` — DIP example with `Exercise`, `IPaymentMethod`, implementations (`PayPal`, `Skrill`, `Payoneer`), and `PaymentManager`

Compiled classes are written to `target/classes/...` by Maven.

## Common Maven Commands
- Compile: `mvn clean compile`
- Package (no runnable fat-jar configured yet): `mvn clean package`
- Clean build artifacts: `mvn clean`

## Scripts and Automation
There are no custom scripts in this module. Consider adding:
- TODO: Configure `maven-exec-plugin` to run examples via `mvn exec:java -Dexec.mainClass=...`
- TODO: Optionally add `maven-shade-plugin` to produce a runnable fat-jar for specific demos

## Configuration / Environment Variables
- None is required for these examples.

## Tests
There are currently no automated tests in this module.
- TODO: Introduce unit tests (e.g., JUnit 5 + Maven Surefire) to validate the behaviors of each principle’s example classes.

## How to Run Specific Examples
- Open/Closed Principle (OCP):
  - `mvn compile && java -cp target/classes com.learn2code.openclosed.Exercise`
- Dependency Inversion Principle (DIP):
  - `mvn compile && java -cp target/classes com.learn2code.dependencyinversion.Exercise`
- Interface Segregation Principle (ISP):
  - `mvn compile && java -cp target/classes com.learn2code.interfacesegregation.Exercise`
- Single Responsibility Principle (SRP):
  - `mvn compile && java -cp target/classes com.learn2code.singleresponsibility.Exercise`

## Known Limitations
- No executable configuration via Maven plugins by default.
- No tests present.

## License
- TODO: Add a license file (e.g., MIT, Apache-2.0). Until then, usage terms are unspecified.

---
