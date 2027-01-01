# Anime Manager

A RESTful API for managing anime records, built with Java and Spring Boot. The application uses MySQL for data persistence and Spring Data JPA for database operations.

## Technologies

- **Java 21**
- **Spring Boot 4.2.1**
- **Spring Data JPA**
- **MySQL 8.4**
- **Maven**
- **Docker**
- **Lombok**

## Features

- Retrieve anime records.
- Register new anime.
- Persist anime data in a MySQL database.
- REST API architecture.

## Requirements

Before running the application, make sure you have:

- Java 21 or later.
- Docker and Docker Compose.
- Git.

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/Tengen2907/anime-manager.git
cd anime-manager
```

### 2. Configure environment variables

Create your environment file:

```bash
cp .env.example .env
```

Configure the variables in `.env`:

```env
MYSQL_DATABASE=anime_manager
DB_USERNAME=anime_app
DB_PASSWORD=your_secure_password
```

Replace `your_secure_password` with a secure password of your choice.

**Important:** Never commit your `.env` file or expose database credentials.

### 3. Start the MySQL database

```bash
docker compose up -d
```

### 4. Run the application

On Linux:

```bash
./mvnw spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

## API Endpoints

Base URL:

```text
http://localhost:8080
```

| Method | Endpoint | Description |
|---|---|---|
| GET | `/animes` | Retrieve anime records |
| POST | `/animes` | Register a new anime |

### Example: Register an anime

**POST** `/animes`

Request body:

```json
{
  "name": "One Piece"
}
```

## Database

The application uses MySQL as its relational database and Spring Data JPA for persistence.

Docker Compose provides the MySQL database service.

## Project Status

This project is part of my journey in learning backend development with Java and Spring Boot.

## Author

**Estêvão Novela Júnior**

GitHub: [@Tengen2907](https://github.com/Tengen2907)
