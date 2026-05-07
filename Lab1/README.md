# Lab 1: Choose a Workflow, Ground It with Context, Verify

**Goal:** Run the same portable operating loop on three different tasks and feel where the right *model tier* changes the outcome.

The deck calls this the "portable operating loop": **Task brief → Plan → Execute → Verify → Review**. It transfers across agents (Claude Code, Codex, Gemini CLI, AI Assistant, Junie, Cursor). Lab 1 keeps the loop fixed and varies the task — and therefore the reasoning depth required.

## Scenarios

| Scenario | App | Task shape | Recommended tier | Time |
|----------|-----|------------|------------------|------|
| [Scenario 1](Scenario1/) | Report Service | Narrow bug fix, clear symptom, tight verification | **Fast iteration tier** (e.g. Claude Haiku, Codex Mini, Gemini Flash) | ~10 min |
| [Scenario 2](Scenario2/) | Support Tickets | Bounded feature work, multiple files, some design choices | **Balanced daily tier** (e.g. Claude Sonnet, Codex, Gemini Pro) | ~10 min |
| [Scenario 3](Scenario3/) | Meeting Rooms | Persistence and concurrency, cross-cutting behavior, high ambiguity | **Flagship reasoning tier** (e.g. Claude Opus, Codex GPT, Gemini Pro) | ~15 min |

## How each scenario works

You run the **same five-step loop** on all three. Only the model tier and the task itself change.

| Step | What you do |
|------|-------------|
| Task brief | Write a 4-field brief: Goal / Context / Constraints / Done-when. |
| Plan | Ask the agent to read the relevant files and propose a 2–6 step plan before editing. Approve or push back. |
| Execute | Let the agent implement only what the brief asks for. |
| Verify | Run `./gradlew test`. Reproduce the behavior. Read the actual output. |
| Review | Diff the change. Was the fix minimal? Did it preserve existing behavior? |

## What to look for

- **Task fit:** Was the brief clear and bounded? Was the model tier right-sized?
- **Evidence:** What checks were run? What proved success? What still needs review?
- **Outcome quality:** Was the fix minimal? Did it preserve existing behavior? Would you trust it in a real code review?

## Prerequisites

- Java 25
- An AI coding agent (Claude Code, Codex, Gemini CLI, AI Assistant, Junie, Cursor, etc.)

## Getting started

Each scenario is a self-contained Spring Boot project. Navigate to the scenario directory and run:

```bash
cd Scenario1
./gradlew build
./gradlew test
```

Read the scenario's `README.md` for task-specific instructions.

## Tech stack

- Java 25
- Spring Boot 4.0.4
- Gradle 9.4.1 (wrapper included per scenario)
- SpringDoc OpenAPI 3.0.2
- JUnit 5 / AssertJ
- H2 in-memory database (Scenario 3 only)
