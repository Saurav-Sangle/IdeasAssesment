# IdeasAssessment

A small Spring Boot application to manage seasonal pricing using date ranges. It demonstrates two approaches to handling overlapping seasons:

- Reject overlaps (basic service)
- Split existing seasons to insert a new season with its own price (advanced service)


## Overview

This project stores seasonal price ranges (startDate, endDate, price) and provides business logic to ensure seasons do not unintentionally conflict.

Two service behaviors are implemented:

1. A conservative service that rejects any overlapping season.
2. An advanced service that resolves overlaps by splitting existing seasons and inserting the new season range.


## Features

- Add a season (with overlap validation)
- Add a season with automatic splitting of existing seasons to avoid conflicts
- H2 in-memory database pre-loaded with sample data for development and tests
- Unit / integration tests using JUnit 5 and @SpringBootTest


## Technologies

- Java 17
- Spring Boot
- Spring Data JPA
- H2 in-memory database (development/testing)
- Lombok
- JUnit 5
- Maven


## Key services & utilities

- SeasonService
  - checkAndCreateSeason(startDate, endDate, price)
  - Behavior: fetches existing seasons and rejects creation if any overlap is detected.

- AdvancedSeasonService
  - splitSeason(startDate, endDate, price)
  - Behavior: when a new season overlaps an existing one, the existing season is removed and replaced by 0–3 records (left, middle, right) so the new season can be inserted with the requested price.
  - Marked @Transactional to ensure atomicity of delete/insert operations.

- SeasonOverlapUtil
  - Centralized overlap detection utility used by services.


## Running the application (Quick start)

Requirements:

- Java 17+
- Maven

From the project root run:

```bash
mvn clean package
java -jar target/IdeasAssesment-1.0-SNAPSHOT.jar
```

The application starts on the default Spring Boot port (8080) unless overridden in `application.properties`.

H2 console is available if enabled in `application.properties` (useful during development).


## API Endpoints

The project exposes simple REST endpoints. Example controllers:

- `POST /seasons` — Add a new season using the basic service (non-overlapping only).
- `POST /seasons/advanced` — Add a new season using the advanced service which will split existing seasons if necessary.
- `GET /seasons` — Fetch all seasons.

(Exact endpoint paths and payload shapes are defined in `src/main/java/com/controller` — `SeasonController` and `AdvancedSeasonController`.)


### Request payload (example)

POST body JSON for creating a season:

```json
{
  "startDate": "2026-12-26",
  "endDate": "2027-01-01",
  "price": 500
}
```

Dates use ISO-8601 format (yyyy-MM-dd).


## Examples (curl)

Create a season (basic):

```bash
curl -X POST http://localhost:8080/seasons \
  -H "Content-Type: application/json" \
  -d '{"startDate":"2026-12-26","endDate":"2027-01-01","price":500}'
```

Create a season (advanced — with splitting):

```bash
curl -X POST http://localhost:8080/seasons/advanced \
  -H "Content-Type: application/json" \
  -d '{"startDate":"2026-12-26","endDate":"2027-01-01","price":500}'
```

Fetch seasons:

```bash
curl http://localhost:8080/seasons
```


## Testing

This project includes integration tests using `@SpringBootTest` with an H2 database. To run tests:

```bash
mvn test
```

The tests cover overlap detection scenarios such as:

- New season inside an existing range
- New season covering an existing range
- Exact range match
- No overlap

## Thank You Vinayak Kadu for this opportunity 
