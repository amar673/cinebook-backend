# CineBook Backend — Spring Boot REST API

<p align="center">
  <strong>REST API powering the CineBook movie ticket booking application.</strong>
</p>

<p align="center">
  <a href="https://cinebook-frontend-pied.vercel.app">Live application</a> ·
  <a href="https://cinebook-backend-oyzb.onrender.com/api/v1/health">Health endpoint</a> ·
  <a href="https://github.com/amar673/cinebook-frontend">Angular frontend</a>
</p>

![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-6DB33F?logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-4169E1?logo=postgresql&logoColor=white)
![REST API](https://img.shields.io/badge/API-REST-informational)

## Overview

CineBook Backend is the server-side application for CineBook. It exposes REST APIs consumed by the Angular frontend and manages application data using PostgreSQL.

The backend covers movie discovery, cinema scheduling, seat inventory, authentication, booking-related workflows and administrative operations.

## Live services

- **API health:** https://cinebook-backend-oyzb.onrender.com/api/v1/health
- **Frontend:** https://cinebook-frontend-pied.vercel.app
- **Frontend source:** https://github.com/amar673/cinebook-frontend

## Technology stack

- Java 21
- Spring Boot 4.2.1
- Spring Security
- JWT authentication
- Spring Data JPA / Hibernate
- PostgreSQL
- Maven

## Core capabilities

### Authentication and authorization
- JWT-based authentication.
- Spring Security integration.
- Role-based access for customer and administrator workflows.
- Protected administrative operations.

### Cinema and show management
- Movie records and metadata.
- Theatre and screen management.
- Seat inventory associated with screens.
- Show scheduling by movie, screen and date.
- Show-specific seat availability and pricing.

### Booking and ticket workflows
- Booking and booking-seat records.
- Payment records associated with bookings.
- Ticket verification using booking identifiers and QR data.
- Check-in workflow with duplicate check-in protection.

### Administration
- Movie, theatre, screen and show management.
- User and booking administration.
- Ticket verification and check-in operations.

## Architecture

```text
Angular client
     |
     | HTTP / JSON
     v
REST controllers
     |
     v
Service layer
     |
     +---- Spring Security / JWT
     |
     v
Repository layer (Spring Data JPA)
     |
     v
PostgreSQL
```

## Run locally

### Prerequisites
- JDK 21
- PostgreSQL
- Maven (or use the included Maven Wrapper)

### Setup
1. Clone the repository.
2. Create a PostgreSQL database for the application.
3. Configure the database connection and application secrets in your local Spring configuration or environment.
4. Run the application using the Maven Wrapper.

```bash
git clone https://github.com/amar673/cinebook-backend.git
cd cinebook-backend
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

Keep credentials and signing secrets outside source control. Do not commit production database passwords, JWT secrets or private environment files.

## Health check

After deployment, check:

https://cinebook-backend-oyzb.onrender.com/api/v1/health

The endpoint reports the application health status.

## Deployment

| Component | Platform |
|---|---|
| Spring Boot API | Render |
| PostgreSQL | Render |
| Angular application | Vercel |

## Related repository

[**CineBook Frontend — Angular application**](https://github.com/amar673/cinebook-frontend)

## Author

**Amar** · [GitHub profile](https://github.com/amar673)
