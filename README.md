# Takeaway Coffee Shop

A Spring Boot web application for ordering coffee shop menu items.

## Features

- Customers can view available menu items and place orders.
- Administrators can add, edit, and delete menu items.
- Administrators can view orders and update their statuses.
- PostgreSQL stores customers, menu items, orders, and order items.
- The application uses a layered structure: controller, service, repository, and model.

## Technologies

- Java 17
- Spring Boot
- Spring JDBC
- PostgreSQL
- Thymeleaf
- Maven

## Database setup

Create a PostgreSQL database named `takeaway_coffee_shop`.

Set your database username and password in `src/main/resources/application.properties`.
Do not publish your real password to GitHub.

The application initializes the tables using `schema.sql` and loads sample menu items using `data.sql`.

## Run the application

From the project root, run:

```bash
./mvnw spring-boot:run