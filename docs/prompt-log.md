# Prompt Log

Running log of requests and outcomes in this project.

## 2026-12-17

### Update AGENTS.md with correct stack
- Corrected stack section: pinned JUnit 5.10.2 / Rest Assured 5.4.0 from `pom.xml`, documented Petstore as `swaggerapi/petstore3` Docker image via `app/docker-compose.yml`.
- Fixed test path convention: no `api-tests/` module exists; tests live in `src/test/java/com/example/petstore/` under `PetstoreApiTest` base class.

### Generate a test for POST /pet
- Created `AddPetTest.java` with `addPetWithValidPet_returnsPetAndTimeUnder2s`: posts a valid Pet, asserts 200 + echoed fields + response time < 2s, deletes pet in `finally`.
- Verified against running Petstore: 1 test, 0 failures.

### Add a second negative test case for POST /pet
- Explored negative cases with curl: missing `name`/`photoUrls` return 200 (Petstore accepts them), malformed JSON returns 400, missing `id` returns 500.
- Added `addPetWithMalformedJson_returns400AndTimeUnder2s` asserting 400.
- Extracted `petJson`, `nextPetId`, `deletePet` helpers to avoid duplication.
- Result: 2 tests, 0 failures.

### Refactor tests for reusability with PicoContainer
- Added `org.picocontainer:picocontainer:2.16` (test scope) to `pom.xml`.
- New layers:
  - `config/PetstoreConfig` — base URI from `petstore.base.uri` system property.
  - `client/PetApiClient` — generic `get`/`post`/`delete` methods returning Rest Assured `Response`.
  - `PicoContainerExtension` — JUnit 5 extension (`@ExtendWith`), fresh container per test, resolves components into test method parameters.
- Refactored `AddPetTest` and `FindPetsByStatusTest` to use parameter-injected `PetApiClient`; deleted `PetstoreApiTest` base class.
- Fixed compile error: `addComponent` requires `MutablePicoContainer` type.
- Result: 3 tests, 0 failures.

### Update AGENTS.md with refactor changes
- Added PicoContainer to stack, new "Architecture" section documenting the three layers, updated conventions (no base class; `@ExtendWith` + `PetApiClient` parameter; tests contain assertions only).
- Note: test files were subsequently deleted by user.

### Create docs/prompt-log.md
- This file.

### Update AGENTS.md to add prompt-log rule
- Added convention: log every completed request in `docs/prompt-log.md` (date, request summary, changes made, verification results).

### Create .github/workflows/ci.yml
- GitHub Actions workflow: checkout, setup-java 17 (temurin, maven cache), `docker compose -f app/docker-compose.yml up -d`, readiness poll on `/api/v3/pet/findByStatus?status=available` (up to 60s), `mvn test`, compose down (`if: always()`).
- Triggers on push to main and pull requests.

### Fix API test workflow directory and Java compiler configuration
- Removed the nonexistent `api-tests` working directory and corrected Surefire report upload path to the repository-root `target/surefire-reports/`.
- Added `maven-compiler-plugin` 3.13.0 with Java 17 release configuration so Maven can compile the test sources.
- Verified end to end with Petstore running: 3 tests passed, 0 failures, 0 errors, 0 skipped.
