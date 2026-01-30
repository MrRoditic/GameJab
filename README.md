# GameJab (Spring Boot MVP)

A modern, gamer-centric web app built with Spring Boot, Thymeleaf, and MySQL.

## Prerequisites

- **Java 17** or higher (tested on Java 25)
- **Maven 3.6+**
- **MySQL 8.0+**

## 1) Database Setup

1. Create a MySQL database named `GameJab`:
   ```sql
   CREATE DATABASE GameJab;
   ```
2. Run the SQL scripts in the project root:
   - First: `schema.sql` (Creates tables)
   - Second: `seed_games.sql` (Populates initial data)

## 2) Configuration

Edit **[application.properties](file:///src/main/resources/application.properties)** to match your local database credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/GameJab?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

## 3) Run the App

Open a terminal in the project root (`d:\Hack01\GameJab`) and run:

```bash
mvn spring-boot:run
```

Wait for the "Started GameJabApplication" log message.

## 4) Usage

Open your browser to:
**http://localhost:8080**

### Features (MVP)
- **Home**: Modern glassmorphism UI listing games.
- **Forum**: Site-wide and per-game discussions.
- **Reviews**: Create and edit game reviews.
- **Profile**: User stats.
- **Chat**: (Currently disabled/hidden in MVP UI).

## Troubleshooting

- **Port 8080 already in use?**
  Add `server.port=9090` to `application.properties` and restart.
- **Database connection error?**
  Double-check `application.properties` password and ensure MySQL service is running.

