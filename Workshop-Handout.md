# AI Coding Agents — Best Practices

## Workshop Take-Home Reference

---

**How to use this document:**

- **Pin pages 2–3** near your monitor — the pattern quick-reference tables
- **Copy templates** from Appendix A into your repo on day one
- **Follow the 4-week plan** in Appendix B to build team habits

---

**Contents**

1. [Section 1: Foundations](#section-1-foundations)
2. [Section 2: Prompt Engineering Patterns](#section-2-prompt-engineering-patterns)
3. [Appendix A: Copy-Paste Templates](#appendix-a-copy-paste-templates)
4. [Appendix B: 4-Week Adoption Plan](#appendix-b-4-week-adoption-plan)

---

## Section 1: Foundations

### Why agentic tools change the workflow

Coding agents act, not just answer — they read files, change code, run commands, call tools, and loop on feedback. That makes **workflow design part of prompting**. Agentic work must be:

- **Bounded** — explicit limits on which files and commands are in scope, what cannot change at all (tests, schemas, dependencies). A clear fence beats persuasive wording.
- **Provably done** — verification steps, failing cases reproduced, evidence captured. A plausible answer is not an acceptable engineering outcome.

Best practice shifts from clever phrasing to **context, boundaries, verification, review**, and choosing the right workflow for the task.

### The Portable Operating Loop

Every coding agent — regardless of vendor — runs the same loop. Learn it once, transfer it across Claude Code, Codex, Gemini CLI, AI Assistant, Junie, Cursor.

```
Task brief  →  Plan  →  Execute  →  Verify  →  Review
   ↑                                              |
   +-------- iterate if tests fail or scope shifts ------+
```

| Step | What happens |
|------|--------------|
| **Task brief** | Goal / Context / Constraints / Done when |
| **Plan** | Scope / Files / Risks / Test path |
| **Execute** | Implement only what the brief asks for |
| **Verify** | Run checks and tests; reproduce the behavior; collect evidence |
| **Review** | Diff, comment, follow-up prompt |

### Agent vs. Model

An **agent** is the runtime that drives the loop, holds context, and uses tools. A **model** is the reasoning engine the agent calls — stateless, generates the next step.

> **Pick the agent for the working surface (IDE, terminal, ADE). Pick the model tier for the task at hand.**

### Where each agent looks for project rules

| Agent | Project rule file |
|-------|-------------------|
| **Claude Code** | `CLAUDE.md` |
| **Codex** | `AGENTS.md` |
| **Gemini CLI** | `GEMINI.md` |
| **Junie** | `.junie/guidelines.md` |
| **AI Assistant** | `.aiassistant/rules/*.md` |

### Model Tier Matching

Use a stronger tier when the task is uncertain, cross-cutting, or architecture-sensitive. Use faster tiers when the task is narrow and verification is tight.

| Task shape | Tier | Example agent · model |
|------------|------|------------------------|
| Narrow fixes, small edits, simple transformations, tightly bounded with strong tests | **Fast iteration** | Claude Code · Haiku · Codex · Mini · Gemini CLI · Flash |
| Routine feature work, moderate bug fixing, API extensions, sorting/filtering | **Balanced daily** | Claude Code · Sonnet · Codex · Codex · Gemini CLI · Pro |
| Architecture, persistence and concurrency, complex debugging, cross-cutting refactors | **Flagship reasoning** | Claude Code · Opus · Codex · GPT · Gemini CLI · Pro |

### Lab 1 — Same loop, different model tiers

Lab 1 keeps the operating loop fixed and varies the task — and therefore the reasoning depth required.

| Scenario | App | Task shape | Recommended tier | Time |
|----------|-----|------------|------------------|------|
| **Scenario 1** | Report Service | Narrow bug fix, clear symptom, tight verification | Fast iteration | ~10 min |
| **Scenario 2** | Support Tickets | Bounded feature work, multiple files, some design choices | Balanced daily | ~10 min |
| **Scenario 3** | Meeting Rooms | Persistence and concurrency, cross-cutting, high ambiguity | Flagship reasoning | ~15 min |

**What to look for:** task fit (was the brief bounded, was the tier right-sized?), evidence (what proved success?), outcome quality (was the fix minimal, would you trust it in code review?).

---

## Section 2: Prompt Engineering Patterns

### Six principles that travel across agents

| # | Principle | One-liner |
|---|-----------|-----------|
| 1 | **Be specific** | Name the file, function, or module. Say what observable change you want. |
| 2 | **Ground the task** | Attach repo files, logs, errors, specs — facts beat guesses. |
| 3 | **Bound autonomy** | State the outcome, the work area, and what constraints matter. |
| 4 | **Request proof** | Ask for actual test output, diff, or command result — not a written claim. |
| 5 | **Use strong defaults** | Pin the build, test, and run commands the agent should use. |
| 6 | **Write for reuse** | When the same instruction recurs, move it into the project rule file. |

### Pattern Quick Reference

| # | Pattern | One-liner | Lab 2 scenario |
|---|---------|-----------|----------------|
| 1 | Task Briefs | Structure every request as Goal / Context / Constraints / Done-when | Scenario 1 |
| 2 | Planning First | Require a plan before any edits | Scenario 2 |
| 3 | Scope / Tools / Autonomy | Name what's in-bounds, which tools, and how far to go | Scenario 3 |
| 4 | Don't Invent · Read-Before-Write · Protect Tests | Cut the top three coding-agent failure modes | Scenario 3 |
| 5 | Stop Conditions | Iteration caps, escalation, anti-overengineering | Scenario 3 |
| 6 | Project Rules Files | AGENTS.md / CLAUDE.md / GEMINI.md — durable beats ephemeral | Scenario 3 |
| 7 | Manage Context as a Resource | Reset between tasks, keep sessions focused, watch for drift and looping | All |
| 8 | Observability | Narrate progress, tagged sections, persist state files | Scenario 4 |
| 9 | Reusable Skills | Extract winning prompts into parameterized templates | Scenario 4 |

### Pattern Details

**Pattern 1: Task Briefs**
**Do this:** Structure every request as Goal / Context / Constraints / Done-when.
**Why:** A compact brief beats a sprawling paragraph — it gives the agent a reliable execution frame.
**Anti-pattern:** "Fix the tests." → Agent changes 12 files, weakens assertions, adds unrelated refactors.
```
Goal: Fix flaky OrderServiceTest in CI.
Context: Failing CI log, OrderService module.
Constraints: Only order-service/; no schema changes.
Done when: ./gradlew :order-service:test passes.
```

**Pattern 2: Planning First**
**Do this:** For anything beyond a trivial change, require a 2–6 step plan before any edit.
**Why:** The plan is a review surface. You can say "yes, and" or "no, narrow it." Plan first, execute second, review third — mixing these phases is where most agent runs go wrong.
**Anti-pattern:** Agent immediately starts editing, then backs out half the changes after tests fail.
```
Before making any changes:
1. Read the relevant files; identify the root cause.
2. Propose a 2–6 step plan: read → analyze → propose → edit → verify.
3. Wait for approval before applying any edit.
If verification fails, update the plan with what you learned before retrying.
```

**Pattern 3: Scope / Tools / Autonomy**
**Do this:** Three concrete knobs every coding agent respects.
**Why:** Bounded autonomy prevents the agent from wandering into unrelated modules or infrastructure.
**Anti-pattern:** Agent modifies CI config, upgrades dependencies, and refactors a shared utility while "fixing a bug."
```
Scope:    Only modify files under checkout-service/ and its tests.
Tools:    Read files and run ./gradlew test only. No arbitrary shell;
          do not modify build.gradle or CI files.
Autonomy: Propose a plan, wait for approval, then apply.
```

**Pattern 4: Don't Invent · Read-Before-Write · Protect Tests**
**Do this:** Three short rules that cut the top coding-agent failure modes.
**Why:** A few strong, repeated rules eliminate hallucinated APIs, stale-assumption edits, and test-weakening shortcuts.
**Anti-pattern:** Agent calls `paymentGateway.applyDiscount()` which doesn't exist; weakens an assertion to make a new test pass.
```
Don't invent: Don't make up methods, libraries, or config keys.
              If something isn't in the code or docs you've read, search or ask.
Read before write: Open the files you're about to change, plus their callers
                   and tests, before editing.
Protect tests: Don't weaken, skip, or delete tests to make them pass.
               If a test is genuinely wrong, explain and stop.
```

**Pattern 5: Stop Conditions**
**Do this:** Define "done when", set iteration caps, require escalation.
**Why:** Without explicit limits, agents keep retrying or expanding scope.
**Anti-pattern:** Agent loops 15 times trying to fix the same compilation error, making it worse each iteration.
```
Done when: ./gradlew :order-service:test passes.
Stop rule: at most 3 attempts on the same failing test; then summarize
           what you tried and stop.
Ask for help: if the failure cause is unclear after reading the test
              and the code under test, stop and ask.
No scope creep: do not refactor, rename, or "clean up" anything outside
                the failing test's code path.
```

**Pattern 6: Project Rules Files**
**Do this:** Move stable guidance into the rule file your agent loads automatically. Keep each task prompt focused on the specific goal.
**Why:** Engineer context once, reference it everywhere. Stable conventions belong in the rule file, not pasted into every prompt.
**Anti-pattern:** Pasting the same 20-line preamble into every chat session; pasted code goes stale.
```
Move into the rule file:
  - Repo conventions, architecture boundaries
  - Canonical setup, build, test, verify commands
  - Protected areas, dependency rules, review expectations
  - Repeated failure patterns and lessons learned

Keep in the prompt:
  - The immediate goal and success criteria
  - The exact failing case, ticket, or user-visible change
  - Narrow scope or constraints unique to this task
  - The evidence you want back

Reference files by path; don't paste large blocks of code.
```

**Pattern 7: Manage Context as a Resource**
**Do this:** Treat the context window as finite. Manage it actively, not reactively.
**Why:** As context fills with old messages, file contents, and tool output, reasoning quality drops.
**Anti-pattern:** Stacking three unrelated tasks into one session because "the agent already knows the codebase."
```
Reset between unrelated tasks. Don't reuse a long session for a different goal.
Keep each session focused on one goal; run parallel sessions for independent work.
Keep your project rule file concise — long files get skimmed or ignored.
Watch for drift (edits unrelated files, repeats earlier work) and looping
(same fix attempted with no new info). When you see either, reset the session
before adding more instructions.
```

**Pattern 8: Observability**
**Do this:** Ask the agent to narrate progress and persist state.
**Why:** Enterprises need to see and trust what the agent did, not just the final diff.
**Anti-pattern:** A 500-line diff with no explanation of why each change was made.
```
Narrate progress: "Step 2/5 — updated OrderServiceTest, 1 case still failing."
Use clearly delimited sections: ## Plan, ## Changes, ## Verification.
Use fenced ```diff for edits and ```bash for commands run.
Persist long work to a markdown file (todo.md, plan.md) the agent updates
as it goes — so you can resume after a reset.
Keep prompts, rule files, and skills in source control. Review changes in PRs.
```

**Pattern 9: Reusable Skills**
**Do this:** When a prompt pattern consistently works, save it so you and your team can reuse it.
**Why:** Prompts that work once should become Skills that work every time.
**Anti-pattern:** Re-inventing the same "fix CI failure" prompt from scratch every time.
```
Identify: Spot the prompts you keep rewriting — reproduce a bug from a stack
          trace, add a new endpoint following the existing pattern, write tests
          for a class, review a PR for security issues, run failing CI locally.
Capture:  Save each as a small markdown skill file — name, when to use it,
          prompt template, helper script. Keep skills focused and composable.
Maintain: Treat skills like code — keep them in the repo, review changes in PRs,
          update as patterns evolve. A drifted skill is worse than no skill.
```

### Lab 2 — Refine instructions through evidence and review

Each scenario runs **two rounds**: a vague prompt first (watch where the agent breaks), then apply the technique and rerun. Compare the two runs.

| Scenario | App | Skill practiced | Time |
|----------|-----|-----------------|------|
| **Scenario 1** | Bookstore Inventory | The 4-field task brief | ~15 min |
| **Scenario 2** | Recipe API | Planning as a first-class instruction | ~20 min |
| **Scenario 3** | Order Processing | Guardrails via project rules (`AGENTS.md`) | ~25 min |
| **Scenario 4** | Task Tracker | Turning a winning prompt into a reusable skill | ~25 min |

**What to look for:** Did the agent plan before editing? Did it stay in scope and run verification? Did it stop or escalate when stuck, or keep looping? Could you reuse the instructions you wrote for the next task?

---

## Appendix A: Copy-Paste Templates

### A1. Task Brief Template

```markdown
**Goal**: [What observable change should be visible when the work is done]
**Context**: [Files, logs, error messages, specs the agent should read first]
**Constraints**: [What must stay true — protected files, no new deps, scope]
**Done when**: [Exact command + expected output that proves it works]
```

### A2. Starter AGENTS.md

```markdown
# AGENTS.md

## Repository purpose
[One-line description of what this repo does]

## How to work in this repo
- Start by summarizing the task and proposing a 2–6 step plan.
- Before making any changes, read existing code to understand patterns.
- Keep changes minimal and tightly scoped to the request.
- Prefer existing patterns over introducing new abstractions.
- Do not modify unrelated files.
- If requirements are ambiguous, ask before making broad changes.

## Guardrails
- Don't invent: never call methods, libraries, or config keys you haven't
  verified. Search the codebase first; if still unsure, ask.
- Read before write: inspect every file before modifying it, plus its
  callers and tests.
- Protect tests: do NOT weaken, delete, or skip tests to make new ones pass.
  If a test is genuinely wrong, explain and stop.
- Only modify files directly related to the requested change.
- Only add what was asked. No bonus features, no speculative refactors.
- At most 3 attempts to fix the same error. Then stop and ask.

## Verification
- Run `[your test command]` after every change.
- Report pass/fail counts and the actual command output.
- Do not claim success without evidence.

## Response format
1. Plan
2. Files changed (with brief description)
3. Verification performed (test output)
4. Remaining risks or assumptions

## Commands
- Build: `[build command]`
- Test:  `[test command]`
- Run:   `[run command]`
```

### A3. Guardrails Clause

Paste this into any prompt or AGENTS.md:

```markdown
## Guardrails
- Don't invent. If a method, config key, or library isn't in code you've read, search or ask.
- Read before write. Open the file, its callers, and its tests before editing.
- Protect tests. Never weaken, skip, or delete tests to make new ones pass.
- Scope: only modify files directly related to the stated goal.
- Stop rule: at most 3 attempts on the same error. Then summarize and ask.
- No scope creep: don't refactor, rename, or improve code outside the request.
- Reset the session if you notice drift or looping.
```

### A4. Skill File Template

```markdown
# skill-name

[One-line description of what this skill does and when to use it]

## Arguments

- `$ARG1` — [Description of first parameter]
- `$ARG2` — [Description of second parameter, if needed]

## Steps

1. **Discover relevant files**
   - [How to find the files this skill operates on]

2. **Analyze**
   - [What to look for; specific patterns, annotations, or structures]

3. **Check for issues**
   - [Issue type 1]: [description]
   - [Issue type 2]: [description]

4. **Generate report**
   - Output a markdown table: [Column1] | [Column2] | [Severity] | [Finding]
   - Group by severity: Critical, Warning, Info

## Tool restrictions

Only use: Read, Glob, Grep

## Output format

[Describe or show the expected output structure]
```

---

## Appendix B: 4-Week Adoption Plan

### Week 1: Task Briefs

- [ ] Use Goal / Context / Constraints / Done-when for your next 3 agent interactions
- [ ] Compare results vs. your previous "just ask" approach
- [ ] Note where vague prompts caused the agent to over-scope or guess

### Week 2: Project Rules + Planning

- [ ] Add an AGENTS.md / CLAUDE.md / GEMINI.md to your main repo (Template A2)
- [ ] Start requiring a 2–6 step plan for any task touching 3+ files
- [ ] Commit your rule file and share with your team

### Week 3: Guardrails

- [ ] Add the Guardrails clause to your rule file (Template A3)
- [ ] Apply Don't invent · Read-before-write · Protect tests on the next bug
- [ ] Track: did the agent loop? Touch files it shouldn't? Weaken any test?

### Week 4: Skills + Observability

- [ ] Identify one task you've done 3+ times with an agent
- [ ] Extract it into a Skill file (Template A4) — name, args, steps, output format
- [ ] Add observability instructions to your rule file: narrate progress,
      use ## Plan / ## Changes / ## Verification sections, persist work to todo.md

---

**After 4 weeks, your repo has:** a project rule file, guardrails, at least one reusable Skill, and a team habit of structured agent interaction.

---

*AI Coding Agents — Best Practices Workshop*
