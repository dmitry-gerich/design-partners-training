# AGENTS.md

## Repository purpose
This repository is a small workshop lab used to practice AI coding agent workflows. It is intentionally scoped for quick understanding and focused changes.

## How to work in this repo
- Start by summarizing the task and proposing a short plan.
- Keep changes minimal and tightly scoped to the request.
- Prefer existing patterns and file organization over introducing new abstractions.
- Do not modify unrelated files.
- If requirements are ambiguous, call out the ambiguity before making broad changes.
- Read existing code to learn conventions before proposing changes.

## Verification expectations
- Do not claim success without verification.
- Run relevant tests when available.
- If there is no automated test, provide a clear manual verification path.
- Include evidence of success or clearly state what could not be verified.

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
- Java 25
- Spring Boot 4.0.4
- Gradle wrapper 9.4.1

Do not upgrade or downgrade versions unless explicitly instructed.
