# Checklist

Tick items as you go (`- [x]`). Each week closes when its exit gate is ticked. Details and the reason for each item are in `roadmap.md` and `resources.md`.

**Jiraya:** currently at lesson **100** of 285.

## Week 1: Spring core and Stage 3

Understand IoC/DI, auto-configuration and the path of an HTTP request; make the API meet the contract.

**Read**

- [ ] SSH ch. 1–5 (context, beans, wiring, scopes)
- [ ] Fowler: Inversion of Control Containers and the DI pattern
- [ ] Marco Behler: Spring Boot auto-configuration
- [ ] SSH ch. 7, 8 and 10 (Boot, MVC, REST)
- [ ] RFC 9110 §9.3 and §15, skimmed
- [ ] Spring docs: Web MVC → Exceptions
- [ ] Effective Java items 54, 55, 69–73
- [ ] Spolsky: Unicode and character sets
- [ ] spring.io guide: Testing the Web Layer
- [ ] Chris Beams: How to Write a Git Commit Message

**Jiraya**

- [ ] Lessons 100–111 (exceptions, wrappers, Strings)
- [ ] Lessons 161–165 (equals, hashCode, Big-O)

**Practice**

- [ ] Debugger tour through DispatcherServlet
- [ ] Exercism: 2–3 exercises (exceptions, strings)
- [ ] ADR 0001: package structure

**Watch and courses**

- [ ] Spring Academy: Building a REST API (first modules)

**Build**

- [ ] GitHub repo and branch feat/stage3-contract
- [ ] Review A: contract (204, summary, 400 with a message)
- [ ] Review B: design (output DTO, global errors, no null)
- [ ] Review C: fundamentals (nextId, equals/hashCode, charset)
- [ ] @WebMvcTest for success, validation and 404
- [ ] http/expenses.http with one request per case
- [ ] README with startup and endpoints
- [ ] PR reviewed and merged

**Exit gate**

1. Path of a POST /expenses, from the debugger
2. IoC with the Terraform analogy, and where it breaks
3. How Boot decides what to auto-configure
4. IOException on the interface; checked vs unchecked
5. A bean's default scope and what it implies

- [ ] Answered in writing in `learning-log.md` and approved in review

## Week 2: Testing, domain and design

Understand what makes a test valuable and a module well designed; rebuild Expense with tests.

**Read**

- [ ] Khorikov ch. 1–5
- [ ] Ham Vocke: The Practical Test Pyramid
- [ ] Fowler: Mocks Aren't Stubs
- [ ] Ousterhout, APOSD ch. 1–4
- [ ] Parnas (1972): decomposing systems into modules
- [ ] Effective Java items 10, 11, 17, 64

**Jiraya**

- [ ] Lessons 166–174 (List, Comparator, Iterator)
- [ ] Lessons 175–182 (Set, Map, Queue)
- [ ] Lessons 183–192 (Generics, inner classes)

**Practice**

- [ ] Gilded Rose kata: characterisation tests, then refactor
- [ ] Exercism: 2–3 exercises (collections, generics)
- [ ] Compare your layout with Spring PetClinic

**Watch and courses**

- [ ] Talk: Ian Cooper, TDD Where Did It All Go Wrong
- [ ] Talk: Rich Hickey, Simple Made Easy

**Build**

- [ ] Suite split into unit, slice and integration
- [ ] Immutable Expense with equals/hashCode
- [ ] IDs generated outside the entity
- [ ] One owner for the money rounding policy
- [ ] Monthly summary with Map/EnumMap + ADR
- [ ] PR reviewed and merged

**Exit gate**

1. Khorikov's 4 pillars, with your own test
2. Mock vs stub vs fake in your code
3. The equals/hashCode contract and HashSet
4. Deep modules and information hiding
5. Characterisation tests: what and when

- [ ] Answered in writing in `learning-log.md` and approved in review

## Week 3: Persistence and SQL

Replace the CSV with a database, knowing what JPA sends to it; indexes, transactions, concurrent updates.

**Read**

- [ ] SSH ch. 12–14
- [ ] Use The Index, Luke!
- [ ] DDIA ch. 7 (transactions)
- [ ] Marco Behler: @Transactional in depth
- [ ] Vlad Mihalcea: N+1, IDs, optimistic locking
- [ ] Flyway: Getting started and migrations

**Jiraya**

- [ ] Lessons 252–279 (JDBC in practice)
- [ ] Lessons 246–251 (Builder, Factory, Singleton, DTO)

**Practice**

- [ ] 1M rows in psql: GROUP BY, EXPLAIN ANALYZE, index, compare
- [ ] Hibernate SQL logging: count queries per endpoint

**Watch and courses**

- [ ] A Vlad Mihalcea talk on Hibernate performance

**Build**

- [ ] File-backed H2 (original Stage 4)
- [ ] Postgres in Docker Compose
- [ ] Flyway migrations
- [ ] Summary computed in the database
- [ ] Update endpoint with @Version → 409
- [ ] Index justified by EXPLAIN
- [ ] Repository with no persistence leaks
- [ ] Isolated integration tests
- [ ] PR reviewed and merged

**Exit gate**

1. save() on a new vs existing entity; persistence context
2. The N+1 problem: detect and fix
3. @Transactional: where, why, the internal call
4. Optimistic vs pessimistic; READ COMMITTED anomalies
5. Read your EXPLAIN ANALYZE out loud

- [ ] Answered in writing in `learning-log.md` and approved in review

## Week 4: Professional API and security

An API usable without reading the code, where each user sees only their own data.

**Read**

- [ ] Spring Boot: Validation
- [ ] Spring: Error Responses (ProblemDetail) and RFC 9457
- [ ] springdoc-openapi
- [ ] Spring Security: Architecture and Servlet Authentication
- [ ] Spring Security in Action: architecture, auth, resource server
- [ ] OWASP API Security Top 10

**Jiraya**

- [ ] Lessons 193–202 (lambdas, method references, Optional)
- [ ] Lessons 203–219 (Streams, Collectors, groupingBy)

**Practice**

- [ ] Exercism: 2–3 exercises (streams, Optional)
- [ ] One loop to stream, one stream to loop: which reads better?

**Build**

- [ ] Bean Validation on DTOs
- [ ] Errors as ProblemDetail
- [ ] Pagination and filters
- [ ] OpenAPI
- [ ] User, JWT and per-user isolation
- [ ] Test: user A cannot read user B's expense
- [ ] Testcontainers
- [ ] PR reviewed and merged

**Exit gate**

1. The Spring Security filter chain
2. Authentication vs authorisation in your code
3. Broken object-level authorisation and your test
4. Why bcrypt is slow on purpose
5. Testcontainers vs H2

- [ ] Answered in writing in `learning-log.md` and approved in review

## Week 5: Integration and resilience

Call an external API, publish events, and survive when either fails.

**Read**

- [ ] Release It! 2nd ed.: stability antipatterns and patterns
- [ ] Spring docs: RestClient
- [ ] Resilience4j: CircuitBreaker, Retry, TimeLimiter
- [ ] Brandur: Stripe-like idempotency keys in Postgres
- [ ] microservices.io: Transactional outbox
- [ ] The Fallacies of Distributed Computing
- [ ] Spring for Apache Kafka: introduction

**Jiraya**

- [ ] Lessons 220–228 (threads)
- [ ] Lessons 229–235 (locks, concurrent collections)

**Frontend thread**

- [ ] Ninja: modern JavaScript and TypeScript chapters

**Watch and courses**

- [ ] Confluent Developer: Apache Kafka 101

**Build**

- [ ] Frankfurter client: timeouts, retry+jitter, breaker, cache
- [ ] WireMock tests: slow, 500, timeout
- [ ] Idempotency-Key on POST /expenses
- [ ] ExpenseCreated to Kafka via an outbox
- [ ] Gameday + mini PIR report
- [ ] PR reviewed and merged

**Exit gate**

1. Why a missing timeout is so dangerous
2. When retries make an incident worse
3. What your idempotency key does and doesn't guarantee
4. Dual writes and the outbox
5. At-least-once delivery for consumers

- [ ] Answered in writing in `learning-log.md` and approved in review

## Week 6: Kotlin: budget service

Idiomatic Kotlin, by building a second service that consumes your events.

**Read**

- [ ] Kotlin in Action ch. 1–4
- [ ] Kotlin Koans
- [ ] Guide: Spring Boot and Kotlin
- [ ] Kotlin docs: Calling Java from Kotlin

**Jiraya**

- [ ] Lessons 117–130 (java.time, at 1.5x)
- [ ] Lessons 280–285 (records, pattern matching)

**Frontend thread**

- [ ] Ninja: components, templates, dependency injection

**Watch and courses**

- [ ] Coursera: Kotlin for Java Developers
- [ ] Talk: Brian Goetz, Data-Oriented Programming

**Build**

- [ ] budget-service in Kotlin consuming ExpenseCreated
- [ ] Monthly totals and under/near/over status
- [ ] Idempotent consumer
- [ ] Kotlin test: same event delivered twice
- [ ] PR reviewed and merged

**Exit gate**

1. Nullability and platform types
2. data class vs record
3. final by default and kotlin-spring
4. Correct with duplicate events

- [ ] Answered in writing in `learning-log.md` and approved in review

## Week 7: Production and the JVM

Observable services, measured under load, diagnosed with evidence.

**Read**

- [ ] Spring Boot: Actuator and Observability
- [ ] Java Concurrency in Practice ch. 1–3
- [ ] Troubleshooting Java: profiling, thread and heap dumps
- [ ] k6: Get started and thresholds
- [ ] JEP 444: virtual threads (motivation, goals)

**Jiraya**

- [ ] Lessons 236–245 (Executors, CompletableFuture)

**Frontend thread**

- [ ] Ninja: signals, HTTP, router

**Watch and courses**

- [ ] Talk: Gil Tene, How NOT to Measure Latency
- [ ] Talk: Josh Long, Bootiful Spring Boot

**Build**

- [ ] Metrics, structured logs, trace HTTP → Kafka → budget-service
- [ ] Compose: both services, Postgres, Kafka, Prometheus, Grafana
- [ ] SLOs for your API with a dashboard
- [ ] CI on GitHub Actions
- [ ] k6 test + performance report with dump/JFR
- [ ] Virtual threads experiment, measured
- [ ] PR reviewed and merged

**Exit gate**

1. Why synchronized fails with two instances
2. Race condition vs visibility issue
3. Your SLIs and their instrumentation
4. Your bottleneck: symptom, evidence, fix, numbers
5. What virtual threads do and don't help with

- [ ] Answered in writing in `learning-log.md` and approved in review

## Week 8: Angular and capstone

A working frontend on your API and a finished project you can explain end to end.

**Read**

- [ ] Ninja: forms, observables/RxJS, testing
- [ ] angular.dev: Signals, Forms, Router, HttpClient (reference)

**Watch and courses**

- [ ] Deborah Kurata: Signals and RxJS
- [ ] Loiane Groner: CRUD Angular + Spring

**Build**

- [ ] Login with JWT
- [ ] Paginated, filtered list
- [ ] Create form with validation
- [ ] Summary and budgets pages
- [ ] CORS + one docker compose up
- [ ] Capstone README, ADRs, reports, retrospective

**Exit gate**

1. Signals vs Observables
2. The whole login flow
3. What CORS is and who enforces it
4. The system in 10 minutes, with a diagram

- [ ] Answered in writing in `learning-log.md` and approved in review
