# Architecture (Hexagonal / Ports & Adapters)

**Goal:** keep core domain logic independent from delivery mechanisms (REST) and infrastructure (DB).

## Inside (hexagon)
- `domain`: aggregates, value objects, domain rules
- `application`: use cases + ports (inbound/outbound)

## Outside
- `adapters`: Spring Boot runtime, REST controllers (inbound adapters), JPA repositories (outbound adapters)

## Dependency direction
- `domain` depends on nothing
- `application` depends on `domain`
- `adapters` depends on `application` (and transitively `domain`)

## Diagram

```mermaid
graph TD
  A[REST Controller] -->|inbound adapter| P1[PlaceOrderUseCase]
  P1 --> S1[PlaceOrderService]
  S1 --> D[Domain Model]
  S1 -->|outbound port| P2[OrderRepositoryPort]
  P2 -->|adapter| JPA[(Database)]
```
