# AGENTS.md

## Repository purpose
This repository is a small workshop lab used to practice AI coding agent workflows. It is intentionally scoped for quick understanding and focused changes.

## How to work in this repo
- Start by summarizing the task and proposing a short plan.
- Before making any changes, read existing code to understand patterns and conventions.
- Keep changes minimal and tightly scoped to the request.
- Prefer existing patterns and file organization over introducing new abstractions.
- Do not modify unrelated files.
- If requirements are ambiguous, call out the ambiguity before making broad changes.

## Guardrails
- Never call methods you haven't verified work. Read implementations before using any API.
- Read-before-write: inspect every file before modifying it.
- Do NOT weaken, delete, or skip existing tests to make new ones pass.
- Scope: only modify files directly related to the requested feature.
- Only add what was asked. Do not add features or endpoints beyond the request.
- If you're unsure whether an API works, ask instead of guessing.

## Verification expectations
- Do not claim success without verification.
- Run `./gradlew test` after every change.
- Report the test results including pass/fail counts.
- Include evidence of success or clearly state what could not be verified.

## Response format
When completing a task, report:
1. Plan
2. Files changed (with brief description of each change)
3. Verification performed (test output)
4. Remaining risks or assumptions

## Repository commands
- Build: `./gradlew build`
- Test: `./gradlew test`
- Run app: `./gradlew bootRun`

## Toolchain and framework requirements
- Java 25
- Spring Boot 4.0.4
- Gradle wrapper 9.4.1

Do not upgrade or downgrade versions unless explicitly instructed.
