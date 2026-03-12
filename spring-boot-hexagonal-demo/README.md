# Spring Boot Hexagonal Architecture Demo (Gradle)


Demo project for a conference talk: **Hexagonal Architecture (Ports & Adapters) in Spring Boot**, aligned with **DDD**.

## Introduction

Hexagonal architecture, or ports and adapters, isolates core business logic from external concerns like databases, 
UIs, and APIs. By using interfaces (ports) and implementations (adapters), it enables independent testing, 
prevents technical debt, and allows technology stack changes without impacting business rules.

Why to use it:

* Complex applications with significant business logic.
* Systems requiring long-term maintainability and flexibility.
* Projects where the technology stack (e.g., database, external service) might change.
* 
## Modules

- `domain` — pure domain model (no Spring, no persistence annotations)
- `application` — use cases + ports (interfaces) orchestrating the domain
- `adapters` — Spring Boot app with inbound/outbound adapters (REST + JPA)

**Dependency rule:** dependencies point inward.

```
adapters -> application -> domain
```

## Run

Prereqs: JDK 17+, Gradle 8+ installed.

- Build & test:
  ```bash
  gradle clean test
  ```

- Run the app:
  ```bash
  gradle :adapters:bootRun
  ```

- Call endpoint:
  ```bash
  curl -X POST http://localhost:8080/orders
  ```

## Notes for the talk

- Domain and application modules compile without Spring.
- Spring is only used at the boundary (`adapters`) where we wire ports to adapters.


## CLI inbound adapter

The demo also includes a CLI inbound adapter implemented as a Spring `ApplicationRunner`.

- Run CLI use case:
  ```bash
  gradle :adapters:bootRun --args='--cli.placeOrder'
  ```

- Run as REST service (default):
  ```bash
  gradle :adapters:bootRun
  ```
