# Course: backend Java/Spring by building a real API

Length: **8 weeks, ~20 h/week**, starting 2026-12-07. Main focus on backend (Java, Spring Boot, Kotlin): persistence, security, integration and resilience, production and the JVM. Angular/TypeScript is read from week 5 and built in week 8.

By the end the project is two services (the expense API in Java, a budget service in Kotlin) connected by Kafka, with Postgres, observability, CI and an Angular frontend, all started with one `docker compose up`.

## Where the project came from

The learner built all of this by hand, in stages:

1. `~/repos/personal/java_learn/learn_java`: first OOP exercises.
2. `~/repos/personal/java_learn/java_1`: an expense CLI backed by CSV (challenge 1, in that project's `README.md`) and `CHALLENGE-2.md` with stages 1–5: tests → refactor → Spring API with CSV → JPA → review.
3. This repository: the same domain migrated to Spring Boot. The course starts here, at **Stage 3** of `CHALLENGE-2.md`.

The acceptance criteria of stages 3 and 4 still apply; the roadmap adds depth to them and the weeks that follow.

## Weekly ritual (~20 h)

| Block | Hours | What it is |
|---|---|---|
| Read | ~5 | Chapters/articles from the roadmap, read **before** the code point they relate to |
| Jiraya | ~3 (weeks 1–4), ~1–2 (weeks 5–7) | The Maratona Java lessons set for the week (out of order, on purpose) |
| Frontend thread | ~2 (weeks 5–7) | *Become a Ninja with Angular*, so week 8 starts from knowledge |
| Practice | ~1.5 | Deliberate drills separate from the project: debugger tours, katas, Exercism, measuring with `EXPLAIN`/k6 |
| Build | ~8–9 | The week's deliverable, on a branch, with a PR |
| Review + Teach | ~1.5 | The mentor reviews the PR; the learner writes in `docs/learning-log.md` the explanation of the week's main concept, as if for a junior colleague |

Priority when time runs short: **build > practice > read > Jiraya > courses**. Talks can be watched in dead time.

## Practices that apply every week

- **ADRs:** every significant decision gets a short Architecture Decision Record in `docs/adr/NNNN-title.md` (context, decision, consequences). The reviewer checks the decision against the ADR.
- **Self-review first:** before asking for review, the learner reads their own PR diff top to bottom and fixes what they find.
- **Small PRs:** if a PR goes past ~400 changed lines, split it.
- **Evidence over opinion:** performance and correctness claims come with a measurement, a test or a log line, the way an incident report would.
- **AI as reviewer, not author:** AI tools explain, review and suggest readings; the code in `src/` is written by the learner.

## Exit gate

Every week ends with 3–5 questions (in `roadmap.md`). The learner answers in writing in `learning-log.md`, without looking anything up. The week closes when the answers show the learner understood the mechanism, not just the name of the concept. Otherwise the mentor says what to re-read and asks again.

## Git workflow

- `main` is always green (`./mvnw test` passes).
- One branch per deliverable: `feat/...`, `refactor/...`, `test/...`.
- Small commits, one per decision, with messages in Chris Beams' style (imperative subject, body with the why).
- PR into `main`; the mentor reviews; the learner merges after resolving the points.
- Where it makes sense, the failing test first, then the fix.

## Review format

File at `docs/course/reviews/YYYY-MM-DD-<topic>.md`. Points are grouped by priority:

- **A. Contract and bugs**: behaviour that is wrong against the spec.
- **B. Design**: responsibilities, abstractions, coupling.
- **C. Java fundamentals**: language, collections, exceptions, immutability, concurrency.
- **D. Tests.**

Each point has: the observed problem (with `file:line`), the question the learner must be able to answer, and the reading that answers it. No solutions.

## Checklist

`checklist.md` has a checkbox for every item of every week. The learner ticks items there; `progress.md` holds the summary.
