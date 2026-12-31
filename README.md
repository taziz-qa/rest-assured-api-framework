# REST Assured API Automation Framework

![API Tests](https://github.com/taziz-qa/rest-assured-api-framework/actions/workflows/api-tests.yml/badge.svg)

An API test automation framework built with **Java 17, REST Assured, TestNG, and Maven**, using a Service Object Model (the API equivalent of Page Object Model). The suite runs automatically on every push through GitHub Actions.

The target API is [JSONPlaceholder](https://jsonplaceholder.typicode.com), a free public REST API.

## What it covers

18 tests across two resources:

- **Full CRUD on posts**: GET, POST, PUT, DELETE
- **Users**: get one user, get all users
- **Negative and boundary tests**: post 100 returns 200, post 101 returns 404, user 11 returns 404
- **Contract testing**: responses validated against JSON schemas
- **CI pipeline**: GitHub Actions runs the full suite and uploads the Surefire reports

## Endpoints under test

| Service method | HTTP | Endpoint |
|----------------|------|----------|
| `PostService.getPost(id)` | GET | `/posts/{id}` |
| `PostService.createPost(payload)` | POST | `/posts` |
| `PostService.updatePost(id, payload)` | PUT | `/posts/{id}` |
| `PostService.deletePost(id)` | DELETE | `/posts/{id}` |
| `UserService.getUser(id)` | GET | `/users/{id}` |
| `UserService.getAllUsers()` | GET | `/users` |

## Framework design

| Layer | Responsibility |
|-------|----------------|
| `config/ConfigManager` | Reads environment settings (base URI) from `config.properties` |
| `utils/SpecBuilder` | Builds the reusable REST Assured request specification |
| `services/*Service` | Wraps each endpoint, so tests never build raw HTTP calls |
| `models/` | Request and response models (Jackson serialization) |
| `base/BaseTest` | Shared suite setup that all test classes extend |
| `tests/*ApiTests` | Test cases that only describe expected behavior |

**Key idea:** tests say *what* should happen, services own *how* to call the API, and config owns *where* to call it. Adding a new endpoint means adding one service method and its tests.

## Project structure

```
rest-assured-api-framework/
├── .github/workflows/api-tests.yml
├── src/test/
│   ├── java/com/tazizqa/api/
│   │   ├── base/BaseTest.java
│   │   ├── config/ConfigManager.java
│   │   ├── models/
│   │   │   ├── PostPayload.java
│   │   │   └── UserResponse.java
│   │   ├── services/
│   │   │   ├── PostService.java
│   │   │   └── UserService.java
│   │   ├── utils/SpecBuilder.java
│   │   └── tests/
│   │       ├── PostApiTests.java
│   │       └── UserApiTests.java
│   └── resources/
│       ├── config.properties
│       ├── schemas/
│       │   ├── post-schema.json
│       │   └── user-schema.json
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

## Notes

- **JSONPlaceholder fakes writes.** It accepts POST, PUT, and DELETE requests and returns realistic responses, but nothing is actually saved. The write tests verify the API's response to each request, not persistence. Against a real API, I would add a follow-up GET to confirm the change.
- **New test classes must be registered** in `src/test/resources/testng.xml`, because Maven runs only the classes listed there.

## Tech stack

Java 17 · REST Assured 5.5 · TestNG 7.10 · Jackson · JSON Schema Validator · Maven · GitHub Actions