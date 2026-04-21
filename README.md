# Secure Chat App

**End-to-End Encrypted Real-Time Chat** built with **Spring Boot 4**, JWT authentication, and WebSocket/STOMP.

A production-grade Java project demonstrating secure software development, clean architecture, and cybersecurity best practices — perfect for junior software engineer → cybersecurity analyst portfolio.

## Features

- **Secure Authentication**: Registration & login with BCrypt + JWT (stateless)
- **Zero-trust design**: Server never sees plaintext messages (E2E encryption prepared)
- **Real-time messaging**: WebSocket + STOMP with user queues and topics
- **Clean Architecture**: Domain / Application / Infrastructure / Presentation layers
- **Production-ready security**: CSRF protection, stateless sessions, global exception handling
- **H2 Console** for easy database inspection during development

## 🛠 Tech Stack

| Layer              | Technology                          |
|--------------------|-------------------------------------|
| Backend            | Spring Boot 4.0.5, Java 21          |
| Security           | Spring Security 7, JWT (jjwt 0.13.0), BCrypt |
| Real-time          | WebSocket + STOMP + SockJS          |
| Persistence        | Spring Data JPA + H2                |
| Validation         | Jakarta Validation                  |
| Architecture       | Clean Architecture / Hexagonal      |

## 🚀 Quick Start

1. Clone the repo
2. Run `mvn spring-boot:run` (or via IntelliJ)
3. Open http://localhost:8080/h2-console (JDBC: `jdbc:h2:mem:chatdb`, user: `sa`, pass: `password`)

**API Endpoints (Public)**
- `POST /api/auth/register`
- `POST /api/auth/login`

All other endpoints require `Authorization: Bearer <jwt-token>`

## 📋 Security Features Implemented

- End-to-end encryption ready (RSA + AES in browser – next phase)
- Stateless JWT authentication
- Password hashing with BCrypt (strength 12)
- Input validation + DTOs (prevents mass assignment)
- CSRF protection (disabled only where necessary)
- Global exception handling with clean JSON responses

## 📁 Project Structure
