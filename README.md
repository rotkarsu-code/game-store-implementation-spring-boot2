# GameStore Backend

A Spring Boot backend project for managing a gaming store.

## Features

- Add Games
- View Games
- Delete Games
- MySQL Database Integration
- REST APIs
- Layered Architecture

## Tech Stack

- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Postman

## Project Architecture

Frontend → Controller → Service → Repository → MySQL

## API Endpoints

### Get All Games
GET /games

### Add Game
POST /games

### Delete Game
DELETE /games/{id}

## How to Run

1. Clone repository
2. Configure MySQL in application-local.properties
3. Run: mvn spring-boot:run