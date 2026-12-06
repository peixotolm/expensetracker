# Roadmap: 8 weeks

Short references (SSH, EJ, Khorikov…) and the reason each resource is in the course are in `resources.md`. Every week has five parts: **Read**, **Jiraya**, **Practice** (deliberate drills, separate from the project), **Build** (the deliverable, on a branch with a PR) and **Exit gate**.

From week 5 there is also a **frontend thread** (~2 h/week of *Become a Ninja with Angular*), so week 8 starts from knowledge, not from zero.

---

## Week 1: Spring core and closing Stage 3

**Goal:** understand what Spring does for you (IoC/DI, beans, scopes, auto-configuration, the path of an HTTP request) and make the API meet the Stage 3 contract.

**Read**

| Reading | Relates to |
|---|---|
| SSH ch. 1–5 (context, beans, wiring, scopes) | Who creates `CsvIo`, how many instances, why `synchronized` matters |
| Fowler, *Inversion of Control Containers and the Dependency Injection pattern* | Why the service receives the `ExpenseRepository` interface |
| Marco Behler's guide to how Spring Boot auto-configuration works | What "magic" happened when you added a starter |
| SSH ch. 7, 8, 10 (Spring Boot, MVC, REST) | Review points A1–A4 |
| RFC 9110 §9.3 (methods) and §15 (status codes), skimmed | `201`, `204`, `400`, `404` |
| Spring Framework docs, Web MVC → Exceptions (`@ControllerAdvice`) | B6 |
| EJ items 54, 55, 69–73 (item 73 is review point B8) | B6–B8 |
| Joel Spolsky, *The Absolute Minimum Every Software Developer Absolutely, Positively Must Know About Unicode and Character Sets* | C15, the charset bug |
| spring.io guide *Testing the Web Layer* | D17 |
| Chris Beams, *How to Write a Git Commit Message* | Workflow |

**Jiraya:** 100–111, then 161–165.
**Practice**
- *Debugger tour:* put a breakpoint in `DispatcherServlet.doDispatch`, send a request, and step until you reach your controller. Write down in the learning log every class you passed through.
- Exercism Java track: 2–3 exercises on exceptions and strings.
- Write your first ADR (`docs/adr/0001-...`): package structure, by layer or by feature.

**Build:** branch `feat/stage3-contract` and a PR resolving every point of `reviews/2026-12-06-stage3.md`, with `@WebMvcTest` for success, validation and `404`, an `http/expenses.http` file with one request per case, and a README with how to start the app and the endpoints.

**Exit gate**
1. Describe the path of a `POST /expenses` from the moment it reaches the server until the response JSON leaves. Use what you saw in the debugger.
2. What is Inversion of Control? Explain it with the Terraform analogy and say where the analogy breaks down.
3. How does Spring Boot decide which beans to auto-configure?
4. Why shouldn't `IOException` appear on the `ExpenseRepository` interface? Checked vs unchecked: when do you use each?
5. What is a bean's default scope and what does that imply for mutable state?

---

## Week 2: testing, the domain and design

**Goal:** understand what makes a test valuable and what makes a module well designed, then use tests to rebuild `Expense`.

**Read:** Khorikov ch. 1–5 · Ham Vocke, *The Practical Test Pyramid* · Fowler, *Mocks Aren't Stubs* · APOSD ch. 1–4 · Parnas, *On the Criteria To Be Used in Decomposing Systems into Modules* (1972, 6 pages) · EJ items 10, 11, 17, 64.
**Watch:** Ian Cooper, *TDD, Where Did It All Go Wrong* · Rich Hickey, *Simple Made Easy*.
**Jiraya:** 166–192 (List, Comparator, Set, Map, Queue, Generics, inner classes).
**Practice**
- *Gilded Rose refactoring kata* (Emily Bache's repository, Java version): write characterisation tests first, then refactor. It's the classic drill for changing ugly code safely.
- Exercism: 2–3 exercises on collections and generics.
- Read the structure of **Spring PetClinic** (spring-projects/spring-petclinic) and compare its package layout and test layout with yours.

**Build:** the suite split into unit, slice and integration tests; domain tests without Spring; `Expense` rebuilt as immutable, with `equals`/`hashCode`; IDs generated outside the entity; one place that owns the money rounding policy; the monthly summary with `Map`/`EnumMap` (decision justified in an ADR).

**Exit gate**
1. What are Khorikov's four pillars of a good test? Show one of your tests that trades one of them away and say why.
2. Mock vs stub vs fake: which one is your `InMemoryExpenseRepository`, and why is it better than a mock here?
3. What is the `equals`/`hashCode` contract and what breaks in a `HashSet` when it is violated?
4. What is a deep module (Ousterhout), and what did Parnas mean by information hiding? Point at a class of yours that is shallow.
5. What is a characterisation test and when do you write one?

---

## Week 3: persistence and SQL

**Goal:** replace the CSV with a database, knowing what JPA sends to it, and understand indexes, transactions and concurrent updates.

**Read:** SSH ch. 12–14 · *Use The Index, Luke!* (anatomy of an index, the WHERE clause, sorting and grouping) · DDIA ch. 7 (transactions) · Marco Behler's guide to `@Transactional` in depth · Vlad Mihalcea's articles on the N+1 problem, ID generation and optimistic locking · Flyway docs (*Getting started*, migrations).
**Watch:** a Vlad Mihalcea talk on Hibernate performance.
**Jiraya:** 252–279 (JDBC in practice), then 246–251 (Builder, Factory, Singleton, DTO).
**Practice**
- In `psql`, load ~1M rows with `generate_series`, write the monthly-summary query by hand (`GROUP BY`), run `EXPLAIN ANALYZE`, add the right index, and compare the timings. Keep the before and after in the learning log.
- Turn on Hibernate SQL logging and count the queries for each endpoint.

**Build:** file-backed H2 first (Stage 4 as written), then Postgres in Docker Compose; Flyway migrations; database-generated IDs; the summary computed in the database, not in Java; an update endpoint (`PUT`/`PATCH`) protected by optimistic locking (`@Version`, conflict → `409`); an index justified by `EXPLAIN`; isolated integration tests; a repository interface with no persistence leaks.

**Exit gate**
1. What does Hibernate do when you call `save()` on a new entity vs an existing one? What is the persistence context?
2. What is the N+1 problem, how do you detect it and how do you fix it?
3. `@Transactional`: where do you put it, why, and what happens on an internal call within the same bean?
4. Optimistic vs pessimistic locking: what did you choose for updates and why? Which anomaly does `READ COMMITTED` still allow?
5. Why did your index help (or not)? Read your `EXPLAIN ANALYZE` out loud.

---

## Week 4: a professional API and security

**Goal:** an API an external client can use without reading the code, where each user sees only their own data.

**Read:** Spring Boot docs → Validation · Spring Framework docs → Error Responses (`ProblemDetail`) and RFC 9457 · springdoc-openapi docs · Spring Security docs → *Architecture* and *Servlet Authentication* · *Spring Security in Action* (the chapters on the architecture, authentication and OAuth2 resource server) · OWASP API Security Top 10 (the current list; one page per risk).
**Jiraya:** 193–219 (lambdas, method references, Optional, Streams, Collectors, groupingBy).
**Practice:** Exercism, 2–3 exercises on streams and Optional. Then rewrite one loop in your code with streams and one stream back into a loop, and say which reads better.
**Build:** Bean Validation on DTOs; errors as `ProblemDetail`; pagination and filters (category, date range); OpenAPI; a `User` entity with a JPA relationship; JWT authentication; per-user data isolation with a test that proves user A cannot read user B's expense (OWASP API1, broken object-level authorisation); Testcontainers in integration tests.

**Exit gate**
1. Describe the Spring Security filter chain for an authenticated request.
2. Authentication vs authorisation: where does each happen in your code?
3. What is broken object-level authorisation, and which test proves your API is safe from it?
4. Why are hashes like bcrypt slow on purpose?
5. What does Testcontainers give you over H2 in tests?

---

## Week 5: integration and resilience

**Goal:** talk to the outside world safely: call an external HTTP API, publish events, and survive when either one fails.

**Read:** *Release It!* 2nd ed., the stability antipatterns and stability patterns chapters · Spring Framework docs → `RestClient` · Resilience4j docs (CircuitBreaker, Retry, TimeLimiter) · Brandur Leach, *Implementing Stripe-like Idempotency Keys in Postgres* · microservices.io, *Pattern: Transactional outbox* · *The Fallacies of Distributed Computing* (Deutsch's list, with Arnon Rotem-Gal-Oz's explanation) · Spring for Apache Kafka reference (introduction and quick tour).
**Course:** Confluent Developer, *Apache Kafka 101* (free, short).
**Jiraya:** 220–235 (threads, synchronisation, locks, concurrent collections).
**Frontend thread:** *Ninja* — the modern JavaScript and TypeScript chapters.
**Build**
- Multi-currency expenses: convert to EUR with the public Frankfurter API (ECB rates) through `RestClient`, with explicit timeouts, retry with backoff and jitter, a circuit breaker and a short cache. WireMock tests for a slow upstream, a `500` and a timeout.
- An `Idempotency-Key` header on `POST /expenses`.
- An `ExpenseCreated` event published to Kafka (in Docker Compose) through an outbox table.
- **Gameday:** stop Frankfurter (point it at WireMock with faults) and stop Kafka in Compose. Write a short report on how the API behaved, like a mini PIR.

**Exit gate**
1. Why is a missing timeout the most dangerous default in an HTTP client?
2. When do retries make an incident worse, and how do backoff and jitter help?
3. What exactly does your idempotency key guarantee, and what doesn't it?
4. What is the dual-write problem, and how does the outbox solve it?
5. What does at-least-once delivery mean for whoever consumes your events?

---

## Week 6: Kotlin, as a second service

**Goal:** write idiomatic Kotlin and understand what changes from Java, by building a second service that consumes your events.

**Read:** *Kotlin in Action* ch. 1–4 · Kotlin Koans (online) · spring.io guide *Building web applications with Spring Boot and Kotlin* · Kotlin docs → *Calling Java from Kotlin*.
**Course:** Coursera, *Kotlin for Java Developers* (JetBrains).
**Watch:** Brian Goetz, *Data-Oriented Programming in Java*.
**Jiraya:** 117–130 (`java.time` only, at 1.5x speed), then 280–285 (records, pattern matching).
**Frontend thread:** *Ninja* — components, templates, dependency injection.
**Build:** a `budget-service` in Kotlin and Spring Boot, in the same repository: it consumes `ExpenseCreated`, keeps monthly totals per category, exposes budgets with an "under / near / over the limit" status, and is an **idempotent consumer** (each event applied once, even when delivered twice). Tests in Kotlin, including one that delivers the same event twice.

**Exit gate**
1. How does Kotlin handle nullability, and what happens at the Java boundary (platform types)?
2. `data class` vs `record`: what do they share and how do they differ?
3. Why are Kotlin classes `final` by default, and what does the `kotlin-spring` plugin solve?
4. How does your consumer stay correct when the same event arrives twice?

---

## Week 7: production and the JVM (your home turf)

**Goal:** make the two services observable and operable, measure them under load, and diagnose the JVM like an engineer, not just like an operator.

**Read:** Spring Boot docs → Actuator and Observability (Micrometer, tracing) · *Java Concurrency in Practice* ch. 1–3 · *Troubleshooting Java* (the chapters on profiling, thread dumps and heap dumps) · k6 docs (*Get started*, thresholds) · JEP 444 (virtual threads), the motivation and goals sections.
**Watch:** Gil Tene, *How NOT to Measure Latency* · Josh Long, *Bootiful Spring Boot* (latest version).
**Jiraya:** 236–245 (Executors, Callable/Future, CompletableFuture).
**Frontend thread:** *Ninja* — signals, HTTP, router.
**Build**
- Actuator, Micrometer business metrics, structured logs, and a trace that follows one request from HTTP through Kafka into `budget-service`.
- Docker Compose with both services, Postgres, Kafka, Prometheus and Grafana.
- **SLOs you define for your own API**, with a dashboard.
- CI on GitHub Actions: build, tests (including Testcontainers), and a check that fails on red.
- A k6 load test and a written performance report: find one bottleneck, take a thread dump or a JFR recording, fix it, and measure again.
- A measured experiment with virtual threads (`spring.threads.virtual.enabled`): what changed, and why.

**Exit gate**
1. Why does `synchronized` protect nothing with two instances of the app? What protects the data instead?
2. What is a race condition and a visibility issue? Give an example of each.
3. Which SLIs did you choose and how did you instrument them?
4. Walk through your bottleneck: the symptom, the evidence (dump or JFR), the fix, the before/after numbers.
5. What do virtual threads help with, and what don't they help with?

---

## Week 8: Angular and the capstone

**Goal:** a working frontend on top of your API, and a finished project you can explain end to end.

**Read:** *Ninja* — forms, observables/RxJS, testing · angular.dev docs (Signals, Forms, Router, HttpClient) as reference.
**Watch:** Deborah Kurata on Signals and RxJS · Loiane Groner, CRUD Angular + Spring (in Portuguese).
**Build**
- An Angular app: login (JWT), the paginated and filtered list, a create form with validation, the monthly summary and the budgets.
- CORS configured on the backend; the whole stack running with one `docker compose up`.
- **Capstone:** a README with an architecture diagram, the full set of ADRs, the gameday and performance reports linked, and a written retrospective (what you would do differently, and why).

**Exit gate**
1. Signals vs Observables: when do you use each?
2. Explain the whole login flow, from the form to the JWT filter on the backend and back.
3. What is CORS, who enforces it and why does it exist?
4. Present the whole system in 10 minutes, with the diagram: every design decision you'd defend, and one you'd change.
