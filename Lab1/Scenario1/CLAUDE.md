# CLAUDE.md

## Project overview
Workshop lab repository for practicing AI coding agent workflows. This repo contains an intentionally scoped small Java codebase with an embedded search/filtering behavior issue for participants to diagnose and fix.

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
This is Lab 1, Scenario 1. The intended exercise involves a small search/filtering behavior bug. The fix should remain small, avoid redesigning the filtering API, and preserve existing behavior for normal inputs.