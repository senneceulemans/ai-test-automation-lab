# Project rules

## Stack
- Java 17, Maven, JUnit 5 (5.10.2), Rest Assured 5.x (5.4.0), PicoContainer 2.16 (test scope)
- Test target: Swagger Petstore (`swaggerapi/petstore3` Docker image via `app/docker-compose.yml`) at http://localhost:8080/api/v3

## Architecture
- `config/PetstoreConfig` — owns the base URI (`petstore.base.uri` system property, default http://localhost:8080/api/v3)
- `client/PetApiClient` — the only layer that performs HTTP calls; generic `get`/`post`/`delete` methods returning `Response`, constructor-injected config
- `PicoContainerExtension` — JUnit 5 extension (`@ExtendWith`); builds a fresh container per test and resolves registered components into test method parameters
- Tests contain assertions only — never call Rest Assured `given()` directly

## Conventions
- Tests live in src/test/java/com/example/petstore/... one class per resource, multiple tests for 1 resource in the same class
- Test classes use `@ExtendWith(PicoContainerExtension.class)` and receive `PetApiClient` as a test method parameter
- Test names: methodUnderTest_condition_expectedResult
- Base URL comes from config, never hardcoded in tests
- Avoid duplication of code
- Each test creates its own data and cleans up after itself
- Assert status code, key fields and response time; never assert only the status
- Log every completed request in docs/prompt-log.md (date, request summary, changes made, verification results)

## Do not
- Do not invent endpoints or fields that are not in the OpenAPI spec
- Do not add dependencies without asking
- Do not use Thread.sleep