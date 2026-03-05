# Flight Ticket System - Spring Boot

Web application developed with **Spring Boot**, **Thymeleaf**, and **H2 Database** to register and search flight tickets.

## Technologies Used

- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- Thymeleaf
- H2 Database
- Maven

## Features

- Register flight tickets
- Search tickets by code
- Main menu
- Confirmation messages

## Project Architecture

MVC Architecture

Controller → Service → Repository → Database

## Database

This project uses an **in-memory H2 Database**.

Access the H2 console at:

http://localhost:8080/h2-console

JDBC URL:

jdbc:h2:mem:vuelosdb

Usuario:sa
password:

## Running the Project
Clone the repository:
```bash
git clone

mvn spring-boot:run