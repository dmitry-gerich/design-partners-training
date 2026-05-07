# AGENTS.md

## Repository purpose
This repository is a small workshop lab used to practice AI coding agent workflows. It is intentionally scoped for quick understanding and focused changes. The codebase contains an incomplete feature by design — reservation creation and rescheduling are wired but not implemented.

## How to work in this repo
- Start by summarizing the task and proposing a short plan.
- Read and understand the existing code before making changes.
- Keep changes minimal and tightly scoped to the request.
- Prefer existing patterns and file organization over introducing new abstractions.
- Do not modify unrelated files.
- If requirements are ambiguous, call out the ambiguity before making broad changes.
- Preserve the workshop nature of the repository unless explicitly asked for an instructor solution.

## Verification expectations
- Do not claim success without verification.
- Run `./gradlew test` and confirm results.
- If there is no automated test, provide a clear manual verification path.
- Include evidence of success or clearly state what could not be verified.
- The test suite includes concurrency tests — all tests must pass for the feature to be considered complete.

## Response format
When completing a task, report:
1. Plan
2. Files changed
3. Verification performed
4. Remaining risks or assumptions

## Repository commands
- Build: `./gradlew build`
- Test: `./gradlew test`
- Run app: `./gradlew bootRun`

## Toolchain and framework requirements
This repository must use the toolchain and framework versions chosen for the workshop scenario.

When generating or modifying this project:
- use the required Java version for this scenario
- use the required Spring Boot version for this scenario
- use the required Gradle plugin versions for this scenario
- use the required Gradle wrapper version for this scenario
- do not introduce alternative build tools or frameworks
- do not upgrade or downgrade versions unless explicitly instructed

Required versions for this scenario:
- Java 25
- Spring Boot 4.0.4
- Gradle wrapper 9.4.1

Once these versions are established in the repository, treat them as fixed.

If a task appears to require version changes, stop and explain the conflict instead of changing versions automatically.

## Workspace boundary
Treat the current repository root as the only workspace for this task.

Do not read from, copy from, or depend on files outside this repository, including sibling scenario folders or parent directories.

If a required file is missing, create it within this repository rather than reusing files from elsewhere.

## Code guidance
- Keep the code realistic and maintainable.
- Match existing naming and style.
- Avoid unnecessary dependencies.
- Avoid speculative refactors unless explicitly requested.

## Lab safety
This repository is used in a workshop setting. If the task is to prepare participant materials, do not accidentally solve the intended participant exercise unless specifically instructed to create the instructor solution.

## Scenario notes
This repository contains a meeting room reservation system built with Spring Boot, Spring Data JPA, and H2. The application has a service/repository/entity architecture with:
- Room and Reservation JPA entities
- Repositories with overlap detection queries
- An OverlapValidator component for conflict checking
- Read endpoints that work
- Mutation endpoints that are wired but delegate to unimplemented service methods

The participant exercise is to implement the reservation mutation feature so that all tests pass. The test suite defines the expected behavior including concurrency expectations.
