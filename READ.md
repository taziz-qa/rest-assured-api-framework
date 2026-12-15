# REST Assured API Automation Framework

![API Tests](https://github.com/taziz-qa/rest-assured-api-framework/actions/workflows/api-tests.yml/badge.svg)

An API test automation framework built with **Java 17, REST Assured, TestNG, and Maven**, using a Service Object Model (the API equivalent of Page Object Model). Tests run automatically on every push through GitHub Actions.

The target API is [JSONPlaceholder](https://jsonplaceholder.typicode.com), a free public REST API.

## What it covers

- **Happy-path tests**: GET a post, create a post (POST) and verify the response
- **Negative and boundary tests**: post 100 returns 200, post 101 returns 404
- **Contract testing**: responses validated against a JSON schema
- **CI pipeline**: GitHub Actions runs the full suite and uploads the Surefire reports

## Framework design

| Layer | Responsibility |
|-------|----------------|
| `config/ConfigManager` | Reads environment settings (base URI) from `config.properties` |
| `utils/SpecBuilder` | Builds the reusable REST Assured request specification |
| `services/PostService` | Wraps each endpoint, so tests never build raw HTTP calls |
| `models/PostPayload` | POJO for request and response bodies (Jackson serialization) |
| `base/BaseTest` | Shared suite setup that all test classes extend |
| `tests/PostApiTests` | Test cases that only describe expected behavior |

**Key idea:** tests say *what* should happen, services own *how* to call the API, and config owns *where* to call it.

## Project structure

```
rest-assured-api-framework/
├── .github/workflows/api-tests.yml
├── src/test/
│   ├── java/com/tazizqa/api/
│   │   ├── base/BaseTest.java
│   │   ├── config/ConfigManager.java
│   │   ├── models/PostPayload.java
│   │   ├── services/PostService.java
│   │   ├── utils/SpecBuilder.java
│   │   └── tests/PostApiTests.java
│   └── resources/
│       ├── config.properties
│       ├── schemas/post-schema.json
│       └── testng.xml
└── pom.xml
```

## Run it locally

Requirements: Java 17+ and Maven.

```bash
git clone https://github.com/taziz-qa/rest-assured-api-framework.git
cd rest-assured-api-framework
mvn clean test
```

Reports are generated in `target/surefire-reports/`.

## Tech stack

Java 17 · REST Assured 5.5 · TestNG 7.10 · Jackson · JSON Schema Validator · Maven · GitHub Actions