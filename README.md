# Spring AI Budgeting API

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.5-6DB33F)
![Spring AI](https://img.shields.io/badge/Spring%20AI-Enabled-blue)
![MySQL](https://img.shields.io/badge/MySQL-9.6-4479A1)
![Docker](https://img.shields.io/badge/Docker-Enabled-2496ED)
![Gradle](https://img.shields.io/badge/Gradle-9.4.1-02303A)
![License](https://img.shields.io/badge/License-MIT-yellow)

A financial transaction management API built with Java 21, Spring Boot, Spring AI, MySQL, and Docker.

# Spring AI Budgeting API

A financial transaction management API built with **Java 21**, **Spring Boot**, **Spring AI**, **MySQL**, and **Docker**.

This project explores the integration of Artificial Intelligence capabilities into a backend application while maintaining clean architecture principles and separation between business rules and external technologies.

The initial project structure was developed as part of the **DIO Spring Boot Learning Track - Spring AI Final Module** and has been extended with additional improvements focused on software engineering practices, maintainability, and production-oriented development.

---

## Overview

The application allows users to manage financial transactions through a backend API enhanced with AI capabilities.

The main idea is to process natural language and voice commands, allowing users to interact with their financial data in a more intuitive way.

Example workflow:

```text
Audio Input
    ↓
Speech-to-Text (OpenAI Whisper)
    ↓
Spring AI Chat Model
    ↓
Tool Calling
    ↓
Application Use Cases
    ↓
Transaction Persistence
    ↓
AI Generated Response
    ↓
Text-to-Speech
```

---

# Features

## Financial Management

* Create financial transactions
* Persist transaction data
* Query transactions by category
* Domain-driven transaction modeling

## Artificial Intelligence

* Speech-to-text conversion using OpenAI Whisper
* AI Tool Calling with Spring AI
* Natural language interaction with application use cases
* Text-to-speech response generation

## Software Engineering Practices

* Layered architecture
* Domain-driven design concepts
* Repository Pattern
* Dependency Injection
* Structured logging
* Automated testing
* Containerized database environment

---

# Technologies

| Technology      | Purpose                   |
| --------------- | ------------------------- |
| Java 21         | Main programming language |
| Spring Boot     | Backend framework         |
| Spring AI       | AI integration layer      |
| Spring Data JPA | Database persistence      |
| Hibernate       | ORM                       |
| MySQL           | Relational database       |
| Docker          | Database containerization |
| Gradle          | Build automation          |
| Lombok          | Boilerplate reduction     |
| JUnit 5         | Testing                   |

---

# Architecture

The project follows a layered architecture inspired by **Domain-Driven Design (DDD)** and **Clean Architecture concepts**.

```text
src/main/java/dio/budgeting

├── domain
│   ├── Entities
│   ├── Value Objects
│   └── Repository Contracts
│
├── application
│   ├── Use Cases
│   ├── Input Models
│   └── Output Models
│
└── infrastructure
    ├── HTTP Controllers
    ├── Persistence Layer
    └── External Integrations
```

## Layer Responsibilities

### Domain

Contains the core business concepts:

* Transaction entity
* Categories
* Domain identifiers
* Repository interfaces

The domain layer does not depend on frameworks or infrastructure details.

---

### Application

Contains business workflows through use cases.

Examples:

* Persist transactions
* Query transactions
* Expose business capabilities for REST endpoints and AI Tool Calling

---

### Infrastructure

Responsible for communication with external systems:

* REST API
* MySQL database
* JPA repositories
* AI integrations

---

# AI Integration

Spring AI is used to connect business capabilities with AI models.

The application exposes business operations through tools:

```java
@Tool(
    name = "persist-transaction",
    description = "Persiste uma nova transação financeira"
)
```

The AI model can select the appropriate application capability while keeping business logic isolated inside use cases.

This approach prevents AI logic from bypassing application boundaries.

---

# Running the Project

## Requirements

Before running the application, make sure you have:

* Java 21+
* Docker Desktop
* Git
* OpenAI API Key

---

## Clone Repository

```bash
git clone https://github.com/PinchiSZ/spring-ai-budgeting.git

cd spring-ai-budgeting/05-spring-ai
```

---

## Start Database

The project uses Docker Compose to run MySQL.

```bash
docker compose up -d
```

Verify the container:

```bash
docker ps
```

---

## Configure OpenAI API Key

### Windows PowerShell

```powershell
$env:OPENAI_API_KEY="your_api_key_here"
```

### Linux/macOS

```bash
export OPENAI_API_KEY="your_api_key_here"
```

---

## Run Application

```bash
./gradlew bootRun
```

---

## Run Tests

```bash
./gradlew test
```

---

# Development Roadmap

## Completed

* [x] Spring Boot project setup
* [x] Spring AI integration
* [x] Speech-to-text implementation
* [x] AI Tool Calling
* [x] Text-to-speech integration
* [x] MySQL container with Docker Compose
* [x] Initial structured logging implementation

---

## In Progress

* [ ] Global exception handling
* [ ] Bean Validation
* [ ] OpenAPI / Swagger documentation
* [ ] Additional unit tests
* [ ] Integration tests
* [ ] Observability improvements

---

## Future Improvements

* Authentication and authorization
* CI/CD pipeline
* Application monitoring
* Cloud deployment
* Performance optimization

---

# Learning Goals

This repository represents my continuous development journey in backend engineering with Java and Spring Boot.

The focus is not only implementing features, but also applying professional development practices:

* Clean Architecture concepts
* Domain-Driven Design
* SOLID principles
* Logging and observability
* Testing strategies
* API documentation
* Containerization
* Version control workflows

---

# References

* Spring Boot Documentation
  https://spring.io/projects/spring-boot

* Spring AI Documentation
  https://docs.spring.io/spring-ai/reference/

* Docker Documentation
  https://docs.docker.com/

---

# Credits

The initial project structure was developed as part of the **DIO Spring Boot Learning Track - Spring AI Final Project**.

This repository has been extended and improved as part of my backend development studies, focusing on architecture, maintainability, and production-oriented practices.

---

# License

This project is licensed under the MIT License.
