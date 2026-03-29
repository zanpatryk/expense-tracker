# Personal Spending Tracker API

A robust, event-driven microservice backend for tracking personal expenses, automatically calculating analytics, and managing financial data. Built with Spring Boot, MongoDB, and RabbitMQ.

## Architecture
This project implements the CQRS (Command Query Responsibility Segregation) pattern using asynchronous event-driven architecture:
1. Synchronous Flow: Users create expenses via a REST API. Data is immediately persisted to the expense collection in MongoDB.
2. Asynchronous Flow: An ExpenseCreatedEvent is published to a RabbitMQ Fanout Exchange (spending_tracker_exchange).
3. Background Processing: A listener consumes the event and updates a materialized view (daily_analytics collection) in MongoDB via an "Upsert" operation, ensuring lightning-fast dashboard reads without calculating totals on the fly.

## Tech Stack
* Java 21 & Spring Boot 4
* MongoDB (Persistence & Materialized Views)
* RabbitMQ (Message Broker & Dead Lettering)
* Docker & Docker Compose (Infrastructure as Code)
* Lombok (Boilerplate reduction)
* Spring Boot Validation (Request integrity)

## Prerequisites
* Docker and Docker Compose installed (to run the databases).
* Java 21 and Maven installed (if running the app locally outside of Docker).

## How to Run

### Option 1: Run Everything via Docker (Recommended)
Because this project utilizes a Multi-Stage Dockerfile, you do not need Maven or Java installed on your host machine to run it. Simply navigate to the root directory and run:

```bash
docker-compose up -d --build
```

> Note: Docker will automatically download the dependencies, compile the Java code, build the images, and start the MongoDB, RabbitMQ, and Spring Boot containers in the background.


### Option 2: Run the Application Locally
If you prefer to run the infrastructure in Docker but run the Spring Boot application locally via your IDE or Maven for easier debugging:

 1. Start only the infrastructure containers:

```
docker-compose up -d mongodb rabbitmq
```

2. Important Configuration Change: 
Update your src/main/resources/application.properties file. When running the app outside of the Docker network, it cannot resolve the internal Docker container names. You must change the host parameters to localhost:

```
spring.mongodb.uri=mongodb://localhost:27017/spending_tracker
spring.rabbitmq.host=localhost
```
3. Start the application using Maven:

```
mvn spring-boot:run
```

### 3. Access the Services
* API Base URL: http://localhost:8080/api/expenses
* RabbitMQ Management UI: http://localhost:15672 (Credentials: guest / guest)
* MongoDB Connection URI: mongodb://localhost:27017

---

## API Endpoints

### Expense Management
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| POST | /api/expenses | Create a new expense. Expects a JSON body with amount, currency, category, and description. |
| GET | /api/expenses?page=0&size=10 | Get a paginated list of all expenses, sorted by newest first. |
| GET | /api/expenses/{id} | Retrieve a specific expense by its MongoDB ID. |
| DELETE | /api/expenses/{id} | Delete a specific expense by its ID. |

### Analytics & Reports
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| GET | /api/expenses/analytics | Retrieve the raw, pre-calculated analytics data for all days and categories. |
| GET | /api/expenses/analytics/daily?date=YYYY-MM-DD | Get the total amount spent across all categories on a specific day. |
| GET | /api/expenses/analytics/category?category={CAT}&startDate={YYYY-MM-DD}&endDate={YYYY-MM-DD} | Get the total amount spent for a specific category within a date range. |

---

## Fault Tolerance & Error Handling
* Global Exception Handling: The API uses @RestControllerAdvice to intercept errors (e.g., Validation failures, Not Found exceptions, Malformed JSON) and returns clean, standardized 400 Bad Request or 404 Not Found JSON responses instead of stack traces.
* Dead Letter Exchange (DLX): If the background analytics listener fails to process an event (e.g., MongoDB is temporarily down), RabbitMQ will automatically retry 3 times. If it still fails, the message is safely routed to a Dead Letter Queue (create.expense.dlq) via the spending_tracker_dlx exchange to prevent permanent data loss.