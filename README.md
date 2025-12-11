# Kotlin example: spring-boot-starter-max

Minimal Spring Boot + Kotlin app using `spring-boot-starter-max`.

## What’s inside
- Long polling via the starter (auto-start).
- `EchoHandler` + annotation routes (`@MaxUpdateRoute`, `@MaxCommandRoute`, `@MaxCallbackRoute`).
- `LoggingMiddleware`.
- Replies to any incoming message with inline buttons 👍 / 👎.

## How to run
1) Publish the starter locally (if not yet):
   ```bash
   (cd ../spring-boot-starter-max && ./gradlew publishToMavenLocal)
   ```
2) Set your token in `src/main/resources/application.yml` (`max.bot.access-token`).
3) Run the example:
   ```bash
   ./gradlew bootRun
   # or choose another port
   ./gradlew bootRun --args='--server.port=8081'
   ```

Processing logic:
- All updates pass through `LoggingMiddleware`.
- `EchoHandler` logs message text.
- Routes:
  - `@MaxUpdateRoute(message_created)` — any incoming message.
  - `@MaxCommandRoute("/start")` — `/start` command.
  - `@MaxCallbackRoute(payloads = ["demo-btn"])` — callback with payload `demo-btn`.
  - Echo handler also sends a reply with inline buttons.

### macOS / Netty DNS note
- Added `runtimeOnly("io.netty:netty-resolver-dns-native-macos:4.1.115.Final:osx-aarch_64")` to silence the macOS DNS warning. Remove or swap for your OS/arch if needed.

