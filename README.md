
# DemoShop - UptimeOps Sample Application

DemoShop is a Spring Boot-based sample product catalogue
developed to demonstrate automated application deployment,
monitoring, testing and self-healing using UptimeOps.

## Technologies

- Java 17
- Spring Boot 3.5.16
- Maven
- HTML, CSS and JavaScript
- Spring Boot Actuator
- Micrometer Prometheus
- JUnit 5
- Docker

## Features

- Dynamic product catalogue
- Product search and category filtering
- Application version management
- Real-time health indicator
- Prometheus metrics
- Protected failure simulation
- Automated integration tests
- Non-root Docker container execution

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | / | Product catalogue |
| GET | /api/products | Product data |
| GET | /api/version | Build version |
| GET | /actuator/health | Application health |
| GET | /actuator/prometheus | Application metrics |
| POST | /demo/fail | Simulate failure |
| POST | /demo/reset | Restore health |

Failure simulation is disabled by default and requires
explicit activation and a secret token.

## Build and Test

```bash
mvn clean package
```

## Run Locally

```bash
java -jar target/sample-app-1.1.0.jar --server.port=8081
```

## Build Docker Image

```bash
docker build -t uptimeops-sample:1.1.0 .
```

## Run Docker Container

```bash
docker run -d --name demoshop-container \
  -p 127.0.0.1:8082:8080 uptimeops-sample:1.1.0
```

## Test Results

- Total tests: 8
- Passed: 8
- Failed: 0
- Errors: 0

## Project

This application serves as a deployment and monitoring
target for the UptimeOps DevSecOps platform.
