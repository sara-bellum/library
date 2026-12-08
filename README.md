# Library Management System

A Java-based mini-project created for studying **Multi-tier Software Development (MSD)** and preparing for the course exam.

The main goal is to understand software development concepts by applying them in practice. The application will be built incrementally, starting with plain Java and unit tests, then introducing Spring, persistence, REST APIs and security.

## About the application

The application manages a small library, including its books, members and loans. It is divided into three main modules:

| Module | Responsibilities |
| --- | --- |
| Catalog | Manage books, physical copies and availability. |
| Membership | Register members and manage their membership status. |
| Lending | Manage loans, returns and late-return penalties. |

## Business rules

- A book can have multiple physical copies.
- A physical copy cannot have more than one active loan.
- Only active members can borrow books.
- A member can have a maximum of three active loans.
- The standard loan period is 14 days.
- Late returns generate a penalty of 2 RON per day.
- Members can view their own loan history, while librarians can manage books and loans.

## Learning objectives

The project follows the topics covered in the MSD course:

| Course | Topic |
| --- | --- |
| C1 | Build process, TDD, JUnit and Ant |
| C2 | Maven, dependency management and Git |
| C3 | Layered architecture, Spring components, IoC and dependency injection |
| C4 | Domain-Driven Design and business logic components |
| C5 | Data access, repositories, JPA and Hibernate |
| C6 | Application services, modules, DTOs and event-driven architecture |
| C7 | Service-Oriented Architecture and REST principles |
| C8 | REST API implementation with Spring MVC |
| C9 | Spring Data REST and Spring Security |

## Planned technologies

- Java
- Ant and Maven
- JUnit
- Spring Framework and Spring Boot
- Spring Data JPA and Hibernate
- PostgreSQL
- Spring MVC and Spring Data REST
- Spring Security
- Git

## Architecture

The target architecture is a modular monolith with separate domain, application, infrastructure and API layers within each business module.

The project will focus on backend development. No frontend is planned, as the main purpose is to understand and experiment with the concepts taught in the MSD course until course 9.

## Project status

Learning project — under development. Features and technologies will be introduced gradually as each course topic is studied.
