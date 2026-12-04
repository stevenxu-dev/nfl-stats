# nfl-stats

NFL stats platform built with Spring Boot, showing 2025 player and team box scores.

## Tech stack

- Java 21, Spring Boot 4
- Spring Data JPA, H2 (in-memory, for development)
- Planned: MySQL with Flyway, React + TypeScript, Docker

## Data

Player stats come from [nflverse](https://github.com/nflverse/nflverse-data),
licensed under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).

Specific Files Include:
- Weekly player stats for the 2025 season (stats_player_week_2025.csv).
- teams.csv (team names, conferences, divisions) was created for this project.

## Running locally

```bash
./mvnw spring-boot:run
```
(on Windows: mvnw.cmd spring-boot:run)

1. Open up a browser
2. Go to http://localhost:8080/h2-console
3. Ensure the JDBC URL is jdbc:h2:mem:nflstats, and username is sa
4. Test connection to ensure it works
5. Press Connect

## Status

Currently in development
- Teams are imported on startup and available at GET /api/teams and GET /api/teams/{abbr}. Games and player stats are next.