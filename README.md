# 🏗️ BuildAsset Logistics

### On-Demand Construction Equipment Rental & Asset Dispatch System

**BuildAsset Logistics** is a microservices-based backend application developed to simplify construction equipment rental operations, contractor management, rental bookings, payment processing, and equipment dispatch tracking.

The system follows a distributed microservices architecture using Spring Boot and Spring Cloud, providing independent services, centralized API routing, service discovery, and secure authentication.

---

## 🚀 Key Features

- **Contractor Management** – Create, retrieve, update, and delete contractor information.
- **Equipment Management** – Manage construction equipment details and availability.
- **Rental Management** – Handle rental bookings and rental duration calculations.
- **Dispatch Management** – Track equipment dispatch information and update dispatch statuses.
- **Payment Management** – Handle payment-related operations through a dedicated Payment Service.
- **JWT Authentication** – Secure authentication using JSON Web Tokens.
- **API Gateway** – Centralized request routing to backend microservices.
- **Service Discovery** – Dynamic service registration and discovery using Netflix Eureka.
- **Load Balancing** – Distribute requests across available service instances.
- **Database Separation** – Independent MySQL databases for business services.


## 🛠️ Technologies Used

| Programming Language | Java 21 |
| Backend Framework | Spring Boot |
| Microservices | Spring Cloud |
| API Gateway | Spring Cloud Gateway |
| Service Discovery | Netflix Eureka |
| Load Balancing | Spring Cloud LoadBalancer |
| Security | Spring Security, JWT |
| Database | MySQL |
| Build Tool | Maven |
| API Testing | Postman |
| IDE | Spring Tool Suite (STS) |
| Containerization | Docker |
| Container Orchestration | Docker Compose |
| Cloud Platform | AWS EC2 |


## 🏛️ System Architecture

The application follows a microservices architecture in which each service handles a specific business responsibility.

### Microservices Overview

| Service | Responsibility |
|---|---|
| API Gateway | Centralized routing and request handling |
| Eureka Server | Service registration and discovery |
| Auth Service | User authentication and JWT generation |
| Contractor Service | Contractor management |
| Equipment Service | Equipment management |
| Rental Service | Rental booking management |
| Dispatch Service | Equipment dispatch and status tracking |
| Payment Service | Payment-related operations |
| Notification Service | Initial service scaffold for future notification functionality |

### Architecture Flow

1. Client sends HTTP requests through Postman.
2. API Gateway receives incoming requests.
3. JWT authentication validates protected requests.
4. Eureka Server provides service discovery.
5. Spring Cloud LoadBalancer supports service communication.
6. Individual microservices process business operations.
7. MySQL databases store service-specific information.

Each business service maintains its own database to ensure logical separation of data.


## 🔐 Security Implementation

- JWT-based stateless authentication.
- User registration and login functionality.
- Token generation and validation.
- Protected API access through the API Gateway.
- Unauthorized requests are rejected.
- Authentication and authorization are handled through Spring Security.


## 🗄️ Database Design

The application uses MySQL with separate databases for individual services.

| Database | Service |
|---|---|
| auth_db | Auth Service |
| contractor_db | Contractor Service |
| equipment_db | Equipment Service |
| rental_db | Rental Service |
| dispatch_db | Dispatch Service |

Payment Service maintains its own payment-related data storage as configured in the implementation.


## ⚙️ Getting Started

### Prerequisites

Install the following tools:

- Java JDK 21
- Maven
- MySQL Server
- Postman
- Spring Tool Suite (STS) or IntelliJ IDEA
- Git

### Clone Repository

```bash
git clone https://github.com/manishankar04321/BuildAsset-Logistics.git
```

```bash
cd BuildAsset-Logistics
```

### Execution Order

Start the services in the following order:

1. Eureka Server
2. Auth Service
3. Contractor Service
4. Equipment Service
5. Rental Service
6. Dispatch Service
7. Payment Service
8. API Gateway

Notification Service is currently maintained as an initial scaffold and is not part of the implemented business workflow.

---

##  API Testing

Postman is used to validate REST API functionality.

Testing includes:

- User registration and login.
- JWT token generation and validation.
- Authorized and unauthorized API requests.
- Contractor CRUD operations.
- Equipment CRUD operations.
- Rental booking operations.
- Dispatch creation and status updates.
- Payment Service API operations.
- Service registration with Eureka.

---

## ☁️ Cloud Deployment

The application includes AWS EC2 deployment work.

**Cloud Platform:** Amazon Web Services (AWS)

**Compute Service:** Amazon EC2

Deployment configuration and access details are maintained separately.

---

## 🎯 Project Objective

The objective of BuildAsset Logistics is to provide a centralized backend platform for construction equipment rental and dispatch management.

By adopting microservices architecture, the application improves modularity, service independence, maintainability, and scalability.


## 🔮 Future Enhancements

- Complete Notification Service implementation.
- CI/CD pipeline automation.
- Frontend application integration.
- Enhanced centralized monitoring and logging.
- Advanced payment integration.


## 👨‍💻 Team & Academic Details

**Project:** PS048 – On-Demand Construction Equipment Rental & Asset Dispatch System

**Institution:** KL University

**Domain:** Backend Development | Java | Spring Boot | Microservices | Cloud Deployment

---

**Built with Java, Spring Boot, Spring Cloud, MySQL, Docker and AWS.**
