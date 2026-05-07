# CLAUDE.md

## Project overview
Workshop lab repository for practicing AI coding agent workflows. This repo contains an intentionally scoped small Spring Boot codebase in a support ticket domain for a medium-complexity feature implementation exercise.

## Primary instructions
Use `AGENTS.md` as the canonical repository instruction file for workflow, constraints, verification, and response format.

## Commands
- `./gradlew build` — build the project
- `./gradlew test` — run tests
- `./gradlew bootRun` — run the Spring Boot app

## Toolchain constraints
Use and preserve these required versions unless explicitly instructed otherwise:
- Java 25
- Spring Boot 4.0.4
- Gradle wrapper 9.4.1

Do not perform version upgrades, downgrades, or framework substitutions automatically.

## Working guidelines
- Keep changes minimal and tightly scoped.
- Prefer existing patterns over new abstractions.
- Do not modify unrelated files.
- Call out ambiguity before making broad changes.
- Preserve the workshop nature of the repo unless explicitly told otherwise.
- Avoid unnecessary dependencies and speculative refactors.

## Verification
- Always verify changes when possible.
- Do not claim success without evidence.
- If no automated test exists, provide a clear manual verification path.

## Lab context
This scenario is intended to be more complex than a trivial bug fix. The task should require tracing the current search flow, implementing a bounded feature across multiple files, and verifying behavior through tests and Swagger UI.