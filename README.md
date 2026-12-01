# 🛒 Java Spring Boot Microservices eCommerce Platform

A production-ready, scalable eCommerce backend built with **Java**, **Spring Boot**, **Spring Cloud**, **PostgreSQL**, **Docker**, and **CI/CD DevOps** practices.

---

## 🏗️ Architecture Overview

This project follows a distributed microservices architecture designed for fault tolerance, scalability, and independent deployment:

* **API Gateway (`api-gateway`)** – Central entry point handling request routing, rate limiting, and JWT authentication validation.
* **Service Discovery (`discovery-server`)** – Netflix Eureka server for dynamic service registration and discovery.
* **Config Server (`config-server`)** – Centralized external configuration management across environments.
* **User & Auth Service (`user-service`)** – Manages user registration, profiles, roles, and JWT/OAuth2 security.
* **Product Catalog Service (`product-service`)** – Handles product listings, categories, inventory stock, and search.
* **Order Management Service (`order-service`)** – Processes customer orders, tracks statuses, and communicates with inventory/payment services.
* **Payment Service (`payment-service`)** – Integrates payment gateways and handles transaction records.
* **Notification Service (`notification-service`)** – Sends asynchronous order confirmations and alerts via message broker (Kafka / RabbitMQ).

---

## 🛠️ Tech Stack

* **Backend:** Java 17+, Spring Boot 3.x, Spring Cloud (Gateway, Eureka, OpenFeign, Config)
* **Security:** Spring Security, JWT, Keycloak / OAuth2
* **Database:** PostgreSQL (Database-per-service pattern), Spring Data JPA, Flyway
* **Messaging & Resilience:** Apache Kafka / RabbitMQ, Resilience4j (Circuit Breaker)
* **Observability:** Micrometer, Zipkin (Distributed Tracing), Prometheus & Grafana
* **DevOps & Containerization:** Docker, Docker Compose, GitHub Actions (CI/CD), Kubernetes (optional)

---

## 📂 Project Structure

```text
ecommerce-microservices/
├── api-gateway/
├── config-server/
├── discovery-server/
├── user-service/
├── product-service/
├── order-service/
├── payment-service/
├── notification-service/
├── docker-compose.yml
└── README.md
```

---

## 🚀 Getting Started

### Prerequisites

* **Java JDK 17+**
* **Maven 3.8+**
* **Docker & Docker Compose**
* **Git**

### 1. Clone the Repository

```bash
git clone https://github.com/SangeethRaajA/ecom-application.git
cd <ecom-application>
```

### 2. Configure Environment Variables

Create a `.env` file in the root directory and configure your credentials:

```env
POSTGRES_USER=postgres
POSTGRES_PASSWORD=postgres
JWT_SECRET=your_super_secret_jwt_key
```

### 3. Build All Microservices

```bash
mvn clean package -DskipTests
```

### 4. Run with Docker Compose

Spin up PostgreSQL databases, message brokers, monitoring tools, and all Spring Boot microservices:

```bash
docker-compose up --build -d
```

---

## 🌐 Service Ports & Endpoints

| Service | Port | URL / Endpoint |
| :--- | :--- | :--- |
| **API Gateway** | `8080` | `http://localhost:8080` |
| **Eureka Dashboard** | `8761` | `http://localhost:8761` |
| **Config Server** | `8888` | `http://localhost:8888` |
| **User Service** | `8081` | Routed via `/api/users/**` |
| **Product Service** | `8082` | Routed via `/api/products/**` |
| **Order Service** | `8083` | Routed via `/api/orders/**` |
| **Payment Service** | `8084` | Routed via `/api/payments/**` |
| **Zipkin Tracing** | `9411` | `http://localhost:9411` |
| **Grafana Dashboard** | `3000` | `http://localhost:3000` |

---

## ⚙️ DevOps & CI/CD Pipeline

This repository includes automated workflows in `.github/workflows/`:

1. **Build & Test:** Runs unit and integration tests (JUnit 5, Mockito, Testcontainers) on every pull request.
2. **Docker Image Build:** Packages each microservice into lightweight multi-stage Docker images.
3. **Container Registry Push:** Pushes tagged images to Docker Hub / GitHub Container Registry on merges to `main`.
4. **Deployment:** Deploys updated containers to your cloud server or Kubernetes cluster.

---

## 🧪 Running Tests

```bash
mvn test
```

---

## 📄 License

This project is licensed under the MIT License. See the `LICENSE` file for details.
