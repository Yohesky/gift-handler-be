# AGENTS.md

## Build & Run

```bash
./gradlew build          # compile + test
./gradlew test           # run tests only
./gradlew bootRun        # start the app
```

## Architecture

Hexagonal / Clean Architecture with strict package separation:

| Package | Layer | Purpose |
|---|---|---|
| `domain/entities/` | Core | POJO domain objects (Lombok, no framework annotations) |
| `domain/repositories/` | Core | Repository interfaces (ports) — no Spring Data/JPA |
| `application/useCases/` | Application | Business logic (use-case classes) |
| `handlers/` | Inbound | REST controllers — named `*Handler`, not `*Controller` |
| `infrastructure/` | Outbound | Adapter implementations (e.g. `PostgresAdapter implements GiftRepository`) |

- Controllers are called **Handlers** (e.g. `GiftHandler`), not `*Controller`.
- `@SpringBootApplication` entrypoint: `com.gifts.handler.HandlerApplication`
- Group ID: `com.gifts`, artifact: `handler`

## Stack

- Java 21, Gradle (wrapper included), Spring Boot 4.0.6
- Lombok (`@Getter`/`@Setter` on entities)
- PostgreSQL driver as runtime dependency (no JPA/Spring Data yet)
- JUnit 5 with `@SpringBootTest` for integration tests

## Testing

- Single test: `HandlerApplicationTests` — context-load integration test via `@SpringBootTest`
- Run a single test: `./gradlew test --tests "*HandlerApplicationTests"`
- JUnit Platform (`useJUnitPlatform()`)

## Conventions

- Lombok is in `compileOnly` — no `@Data`, prefer `@Getter`/`@Setter`
- Domain layer must remain free of framework annotations
- Repository interfaces live in `domain/repositories/`; implementations live in `infrastructure/`
- Handlers delegate to use-case classes, never call repositories directly

## Code Modification Policy

- Before modifying any file, always present the proposed code changes to the user for review.
- Only apply changes after the user explicitly authorizes them.
- Never edit files without prior user approval.
