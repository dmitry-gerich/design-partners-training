# Lab 2: Refine Instructions Through Evidence and Review

**Goal:** Practice prompt engineering for agentic work — turning vague asks into instructions an agent can execute reliably.

Lab 1 established the portable operating loop: **Task brief → Plan → Execute → Verify → Review**. Lab 2 keeps that loop and changes one variable at a time so you can feel which prompt-engineering technique moved the needle.

## Scenarios

| Scenario | App | Skill Practiced | Time |
|----------|-----|-----------------|------|
| [Scenario 1](Scenario1/) | Bookstore Inventory | The 4-field task brief (Goal / Context / Constraints / Done-when) | ~15 min |
| [Scenario 2](Scenario2/) | Recipe API | Planning as a first-class instruction | ~20 min |
| [Scenario 3](Scenario3/) | Order Processing | Guardrails via project rules (`AGENTS.md`) | ~25 min |
| [Scenario 4](Scenario4/) | Task Tracker | Turning a winning prompt into a reusable skill | ~25 min |

## Prerequisites

- Java 25
- An AI coding agent (Claude Code, Codex, Gemini CLI, AI Assistant, Junie, Cursor, etc.)

## How each scenario works

Each scenario runs **two rounds**:

1. **Round 1 — vague prompt.** Use the unguided prompt the README suggests and watch where the agent breaks.
2. **Round 2 — apply the technique.** Add the prompt-engineering technique the scenario teaches and rerun.

Then compare the two runs: what changed in the agent's behavior, scope, and verification?

## What to look for in both rounds

- Did the agent plan before editing?
- Did it stay in scope and run verification?
- Did it stop or escalate when stuck, or keep looping?
- Could you reuse the instructions you wrote for the next task?

## Getting started

Each scenario is a self-contained Spring Boot project. Navigate to the scenario directory and run:

```bash
cd Scenario1
./gradlew build
./gradlew test
```

Read the scenario's `README.md` for round-by-round instructions.

## Skill progression across scenarios

| Scenario | What you learn | Key insight |
|----------|----------------|-------------|
| 1 | Task briefs | Constraints matter as much as goals. |
| 2 | Planning | Agents don't read code unless told to. |
| 3 | Guardrails (`AGENTS.md`) | Stable rules belong in project rule files, not the prompt. |
| 4 | Reusable skills | A prompt that works twice is a skill — capture it. |

## Tech stack

- Java 25
- Spring Boot 4.0.4
- Gradle 9.4.1 (wrapper included per scenario)
- SpringDoc OpenAPI 3.0.2
- JUnit 5 / AssertJ
