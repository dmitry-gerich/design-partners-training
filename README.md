# AI Coding Agents — Workshop Labs

Hands-on lab repository for the **AI Coding Agents — Best Practices** workshop. Two progressive labs of self-contained Spring Boot scenarios for practicing the portable agent operating loop and prompt-engineering patterns.

## What's here

| Path | What it is |
|------|------------|
| [`Lab1/`](Lab1/) | **Same operating loop, different model tiers** — three scenarios (Report Service, Support Tickets, Meeting Rooms) that escalate from a narrow bug fix to cross-cutting concurrency work. |
| [`Lab2/`](Lab2/) | **Refine instructions through evidence and review** — four scenarios (Bookstore, Recipe API, Order Processing, Task Tracker) that practice task briefs, planning, guardrails, and reusable skills. |
| [`Workshop-Handout.md`](Workshop-Handout.md) | Take-home reference — pattern quick-reference, copy-paste templates, and a 4-week adoption plan. |

## Prerequisites

- Java 25
- An AI coding agent (Claude Code, Codex, Gemini CLI, AI Assistant, Junie, Cursor, etc.)

## Getting started

Each scenario is a self-contained Spring Boot project. Pick a scenario, then:

```bash
cd Lab1/Scenario1
./gradlew build
./gradlew test
```

Read the scenario's `README.md` for round-by-round instructions. Each scenario also ships an `AGENTS.md` and `CLAUDE.md` so your coding agent loads the right project rules automatically.

## Tech stack

- Java 25
- Spring Boot 4.0.4
- Gradle 9.4.1 (wrapper included per scenario)
- SpringDoc OpenAPI 3.0.2
- JUnit 5 / AssertJ
- H2 in-memory database (Lab 1 / Scenario 3 only)
