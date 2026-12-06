# Resources

**Curation rule:** every resource here earns its place by changing how the learner writes or operates code, and each has a "why". Recommend from this list. If you add something, add it with its week and its why, and remove something weaker if the week gets crowded. Prefer one excellent source over three good ones.

For quick lookups ("how do I do X in Spring"), use the official docs first, then Baeldung articles or Dan Vega's videos. These are for finding answers, not reading lists.

## Books

| Ref. | Book | Week | Why |
|---|---|---|---|
| SSH | *Spring Start Here*, Laurențiu Spilcă (Manning) | 1–4 | Spring explained from the why, not the annotations |
| EJ | *Effective Java*, 3rd ed., Joshua Bloch | 1–4, by item | The reference for writing professional Java |
| Khorikov | *Unit Testing: Principles, Practices, and Patterns*, Vladimir Khorikov | 2 | The clearest account of what makes a test worth having |
| APOSD | *A Philosophy of Software Design*, John Ousterhout | 2 | Short; "deep modules" changes how you draw class boundaries |
| DDIA | *Designing Data-Intensive Applications*, Martin Kleppmann, ch. 7 | 3 | Transactions and isolation anomalies, explained properly |
| SSiA | *Spring Security in Action*, 2nd ed., Laurențiu Spilcă | 4 | The deep reference for Spring Security |
| Release It! | *Release It!*, 2nd ed., Michael Nygard | 5 | Stability patterns from the developer side of incidents you have already lived |
| KiA | *Kotlin in Action*, 2nd ed. (Manning) | 6 | Written by people who built the language |
| JCIP | *Java Concurrency in Practice*, Brian Goetz, ch. 1–3 | 7 | Thread safety fundamentals; old but still correct |
| TJ | *Troubleshooting Java*, Laurențiu Spilcă | 7 | Profiling, thread and heap dumps: the JVM from the operator's side |
| Ninja | *Become a Ninja with Angular*, Ninja Squad (the learner owns it; use the latest edition) | 5–8 | Main Angular book, read as the frontend thread |

Reference only, when a question goes deep: *High-Performance Java Persistence* (Vlad Mihalcea), *Refactoring* 2nd ed. ch. 1–3 (Fowler), *Head First Design Patterns* 2nd ed.

*Clean Code* is left out on purpose: APOSD and *Refactoring* teach the same ideas with better judgement.

A subscription to O'Reilly Learning (check whether the employer provides it) or Manning covers almost all of these.

## Papers and classic essays

| Paper | Week | Why |
|---|---|---|
| David Parnas, *On the Criteria To Be Used in Decomposing Systems into Modules* (1972) | 2 | Six pages that define information hiding; every "where should this go?" question traces back here |
| *The Fallacies of Distributed Computing* (L. Peter Deutsch; explained by Arnon Rotem-Gal-Oz) | 5 | The assumptions that break every integration |
| JEP 444, *Virtual Threads* (motivation and goals) | 7 | The primary source on what virtual threads are for |

## Articles

| Article | Week | Why |
|---|---|---|
| Martin Fowler, *Inversion of Control Containers and the Dependency Injection pattern* | 1 | The article that named the concept |
| Marco Behler, guide to Spring Boot auto-configuration | 1 | Removes the "magic" from Spring Boot |
| Joel Spolsky, *The Absolute Minimum Every Software Developer… Must Know About Unicode and Character Sets* | 1 | Explains the charset bug in review point C15 |
| Chris Beams, *How to Write a Git Commit Message* | 1 | Your commits are read by others from now on |
| Ham Vocke, *The Practical Test Pyramid* (martinfowler.com) | 2 | The test pyramid with Spring Boot examples |
| Martin Fowler, *Mocks Aren't Stubs* | 2 | The vocabulary of test doubles |
| Markus Winand, *Use The Index, Luke!* (online) | 3 | How indexes really work, for developers |
| Marco Behler, guide to `@Transactional` in depth | 3 | What the annotation does at runtime, and its traps |
| Vlad Mihalcea's blog: N+1, ID generation, optimistic locking | 3 | The best JPA material available |
| OWASP API Security Top 10 | 4 | The real ways APIs get breached |
| Brandur Leach, *Implementing Stripe-like Idempotency Keys in Postgres* | 5 | Idempotency done properly, with SQL |
| microservices.io, *Pattern: Transactional outbox* | 5 | The standard answer to the dual-write problem |

Specifications: RFC 9110 (HTTP Semantics, week 1) and RFC 9457 (Problem Details, week 4).

## Talks

| Talk | Week | Why |
|---|---|---|
| Ian Cooper, *TDD, Where Did It All Go Wrong* | 2 | Changes how you think about tests and mocks; pairs with Khorikov |
| Rich Hickey, *Simple Made Easy* (Strange Loop 2011) | 2 | Simple vs easy; pairs with APOSD |
| Vlad Mihalcea, a talk on Hibernate/JPA performance | 3 | N+1 and batching, shown live |
| Brian Goetz, *Data-Oriented Programming in Java* | 6 | Records, sealed types and pattern matching, from the language architect |
| Gil Tene, *How NOT to Measure Latency* | 7 | Coordinated omission; read your k6 numbers correctly |
| Josh Long, *Bootiful Spring Boot* (latest version) | 7 | A full modern Spring app in an hour, to tie everything together |
| Deborah Kurata, Angular Signals and RxJS | 8 | The clearest explanation of Angular reactivity |

## Courses

| Course | Week | Why |
|---|---|---|
| Spring Academy, *Building a REST API with Spring Boot* (official, free) | 1–2 | Built by the Spring team, test-first; compare your decisions with theirs |
| Confluent Developer, *Apache Kafka 101* (free) | 5 | Kafka from the producer/consumer side, short |
| Coursera, *Kotlin for Java Developers* (JetBrains) | 6 | Taught by the language's creators |
| Loiane Groner (YouTube, in Portuguese): CRUD Angular + Spring | 8 | Exactly this stack, end to end |

## Practice

| Practice | Week | Why |
|---|---|---|
| Debugger tour of `DispatcherServlet` | 1 | See the framework run instead of imagining it |
| Exercism Java track (free) | 1–4 | Small drills on the week's language topic, with community feedback |
| Gilded Rose refactoring kata (Emily Bache, Java version) | 2 | The classic drill for changing ugly code safely |
| Spring PetClinic (spring-projects/spring-petclinic) | 2 | A reference Spring app to compare structure against |
| `psql` + `EXPLAIN ANALYZE` on 1M rows | 3 | Indexes become real when you measure them |
| Gameday with WireMock faults and a stopped Kafka | 5 | Resilience is only real once you've broken it on purpose |
| k6 load test + thread dump/JFR | 7 | Find and fix a real bottleneck with evidence |

## Tools

The learner uses IntelliJ IDEA Ultimate. Try the API with the IntelliJ HTTP Client (`.http` files committed in the repo); use `curl -v` to see raw requests and responses. Test external APIs with WireMock and databases/Kafka with Testcontainers.

## Maratona Java Virado no Jiraya (DevDojo)

A free Portuguese-language video course. Playlist: https://www.youtube.com/playlist?list=PL62G310vn6nFIsOCC0H-C2infYgwm8SWW (285 lessons, 00–285). The learner was at **lesson 100** on 2026-12-06.

### Course blocks

| Lessons | Topic |
|---|---|
| 00–38 | Fundamentals (types, operators, conditionals, loops, arrays) |
| 39–94 | OOP (classes, methods, constructors, static, association, inheritance, enum, abstract classes, interfaces, polymorphism) |
| 95–105 | Exceptions (Error, RuntimeException, checked, finally, try-with-resources, custom) |
| 106–111 | Wrappers, Strings, StringBuilder |
| 112–130 | Dates and i18n (legacy Date/Calendar, then `java.time`, DateTimeFormatter, ResourceBundle) |
| 131–137 | Regex, Scanner |
| 138–143 | `java.io` |
| 144–158 | `java.nio` |
| 159–160 | Serialisation |
| 161–165 | `equals`, `hashCode`, Big-O |
| 166–174 | List, Comparable/Comparator, binary search, Iterator |
| 175–182 | Set, Map, Queue |
| 183–188 | Generics |
| 189–192 | Inner classes |
| 193–202 | Lambdas, functional interfaces, method references, Optional |
| 203–219 | Streams, Collectors, groupingBy, parallel streams |
| 220–228 | Threads, synchronisation, deadlock, wait/notify |
| 229–235 | Atomics, locks, concurrent collections, blocking queues |
| 236–245 | Executors, Callable/Future, CompletableFuture |
| 246–251 | Patterns: Builder, Factory, Singleton, DTO |
| 252–279 | JDBC in practice (Docker, MySQL, Maven, Lombok, Log4J2, PreparedStatement, transactions, CRUD) |
| 280–281 | JUnit |
| 282–285 | JDK news: records, pattern matching |

### Order in this course (out of order, on purpose)

| Week | Lessons | Why |
|---|---|---|
| 1 | 100–111, then 161–165 | Exceptions and `equals`/`hashCode` are review points |
| 2 | 166–192 | Collections and generics for the domain refactor |
| 3 | 252–279, then 246–251 | SQL by hand before JPA |
| 4 | 193–219 | Streams and Optional enter the code |
| 5 | 220–235 | Threads and locks, before idempotency and concurrent consumers |
| 6 | 117–130 (`java.time` only, 1.5x), 280–285 | Records vs Kotlin's `data class` |
| 7 | 236–245 | Executors and CompletableFuture, next to virtual threads |
| After the course | 131–158 | Regex and IO/NIO; IO was already used in the CSV code |

Optional: 112–116 (legacy date API) and 159–160 (Java serialisation, largely obsolete).
