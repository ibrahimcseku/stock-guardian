# AI Stock Profit Guardian — Phase 0 & 1

## Included
**Phase 0:** Java 21, Spring Boot 3.5.x, Maven, PostgreSQL, Docker Compose, Flyway, Actuator health endpoint, OpenAPI/Swagger and environment-based configuration.

**Phase 1:** Position create/list/get/update, pause/resume/close, status filtering, validation, target-price and invested/target-value/profit calculations using `BigDecimal`, exception handling and calculation unit tests.

## Prerequisites
- JDK 21
- Maven 3.9+
- Docker Desktop (recommended)

## Start database
```bash
docker compose up -d
```
Optional: copy `.env.example` to `.env` and change the local password. Do not commit `.env`. If running Spring Boot directly from a shell, export DB variables yourself; Spring does not automatically load `.env`.

## Run
```bash
mvn clean test
mvn spring-boot:run
```
- API: http://localhost:8080/api/v1
- Swagger: http://localhost:8080/swagger-ui.html
- Health: http://localhost:8080/actuator/health

Local defaults are database `stockguardian`, user `stockguardian_app`, password `change-this-local-password`. Local development only.

## Create a position
```bash
curl -X POST http://localhost:8080/api/v1/positions \
 -H "Content-Type: application/json" \
 -d '{
  "ticker":"NVDA",
  "currency":"USD",
  "quantity":20,
  "averagePurchasePrice":140.00,
  "targetProfitPct":15.0,
  "purchaseDate":"2026-12-01",
  "monitoringStart":"2026-12-11",
  "monitoringEnd":"2027-01-10"
 }'
```
Target price = average purchase price × (1 + target profit percentage / 100). Example target: USD 161.0000.

## Endpoints
- `POST /api/v1/positions`
- `GET /api/v1/positions?status=ACTIVE`
- `GET /api/v1/positions/{id}`
- `PUT /api/v1/positions/{id}`
- `POST /api/v1/positions/{id}/pause`
- `POST /api/v1/positions/{id}/resume`
- `POST /api/v1/positions/{id}/close`
- `GET /api/v1/positions/{id}/calculations`

## Notes and boundaries
- Market data, scheduler, indicators, AI, Telegram, frontend and order execution are later phases and are not implemented here.
- Phase 1 uses one average purchase price per position; multi-lot transactions are not implemented.
- Monetary calculations use `BigDecimal`; result values are rounded to four decimal places for now.
- No broker connection or trade execution exists.
- For future market data, store source timestamp and whether data is real-time, delayed or end-of-day.
- If port 5432 is occupied, change the host port and DB_URL.
- To delete local DB data (destructive): `docker compose down -v`.

## Next
Phase 2: provider-neutral market-data interface and Alpaca adapter, including quote source/freshness metadata and tests.
