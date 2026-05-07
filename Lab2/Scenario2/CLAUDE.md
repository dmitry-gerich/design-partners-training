# CLAUDE.md

## Project overview
Recipe API — a Spring Boot REST API for browsing and searching recipes. This is Scenario 2 of Lab 2, focusing on planning as a prompt engineering skill.

## Primary instructions
Use `AGENTS.md` as the canonical repository instruction file for workflow, constraints, verification, and response format.

## Commands
- `./gradlew build` — build the project
- `./gradlew test` — run tests
- `./gradlew bootRun` — run the Spring Boot app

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
This is Lab 2, Scenario 2. The app has existing endpoints with conventions that new code should follow. Some tests are currently failing because features are not yet implemented.
