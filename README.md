# Employee Management System

![CI](https://github.com/abdullahijaz5961/employee-management-system/actions/workflows/ci.yml/badge.svg)

A small Maven-based Java application that manages employee records and calculates annual salary and bonus. Every push and pull request to `main` is built and tested automatically with GitHub Actions.

## Features

- `Employee` class with name and monthly salary
- Annual salary calculation (monthly salary x 12)
- Bonus calculation based on monthly salary:
  - **10%** if salary is below Rs. 100,000
  - **15%** if salary is Rs. 100,000 or more
- Input validation: blank names and salaries that are zero, negative or not a number throw `IllegalArgumentException`

## Requirements

- JDK 17 or newer
- Maven 3.8 or newer

## Build and test

```
mvn clean
mvn compile
mvn test
mvn package
```

The packaged JAR is created at `target/employee-management-system-1.0.0.jar`.

## Tests

8 JUnit 5 tests in `EmployeeTest.java` cover:

| Case | Salary (Rs./month) | Expected |
|---|---|---|
| Annual salary | 50,000 | 600,000 |
| 10% bonus | 50,000 | 5,000 |
| 10% bonus, just below limit | 99,999 | 9,999.90 |
| 15% bonus, at limit | 100,000 | 15,000 |
| 15% bonus, above limit | 200,000 | 30,000 |
| Invalid salary | -1, 0, NaN | `IllegalArgumentException` |

## CI/CD pipeline

The workflow in `.github/workflows/ci.yml` runs on every push and pull request to `main`. It sets up JDK 17, then runs `mvn clean compile`, `mvn test` and `mvn package`. If any test fails, the pipeline fails.

## Project structure

```
employee-management-system/
├── pom.xml
├── .github/workflows/ci.yml
└── src/
    ├── main/java/com/company/ems/Employee.java
    └── test/java/com/company/ems/EmployeeTest.java
```
