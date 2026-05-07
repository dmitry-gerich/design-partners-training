# CLAUDE.md

## Project overview
Order Processing Service — a Spring Boot REST API for managing orders. This is Scenario 3 of Lab 2, focusing on guardrails and project rules files.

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
This is Lab 2, Scenario 3. The task involves adding promo code support. Be careful — the codebase contains APIs that may not be fully implemented, files that must not be modified, and tests that must not be weakened.
