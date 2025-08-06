# Donation Marketplace - Microservices Backend

A free platform where people can donate items in good condition. No payments or pricing features—just donation listings, browsing, and requests for pickup.

## 🏗️ Architecture

This project follows a microservices architecture with the following services:

- **API Gateway**: Routes requests and handles authentication/authorization
- **User Service**: Manages user registration, login, and JWT token issuance
- **Donor Service**: Handles donation item posting and management
- **Receiver Service**: Manages item browsing and pickup requests
- **Item Service**: Handles item metadata and storage

## 🛠️ Tech Stack

- **Spring Boot** (each microservice)
- **Spring Security** (JWT + OAuth2)
- **Spring Cloud Gateway** (API Gateway)
- **MongoDB** for flexible schema design
- **Eureka** for service discovery
- **Swagger/OpenAPI** for REST documentation
- **Maven** for builds
- **Docker** for containerization
- **Docker Compose** for orchestration

## 🚀 Quick Start

### Prerequisites
- Docker and Docker Compose
- Java 17+
- Maven 3.6+

### Running the Application

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd Donation_Marketplace
   ```

2. **Start all services using Docker Compose**
   ```bash
   docker-compose up -d
   ```

3. **Access the services**
   - API Gateway: http://localhost:8080
   - User Service: http://localhost:8081
   - Donor Service: http://localhost:8082
   - Receiver Service: http://localhost:8083
   - Item Service: http://localhost:8084
   - Eureka Server: http://localhost:8761
   - MongoDB: localhost:27017

## 📋 API Documentation

Once the services are running, you can access the Swagger documentation:

- API Gateway: http://localhost:8080/swagger-ui.html
- User Service: http://localhost:8081/swagger-ui.html
- Donor Service: http://localhost:8082/swagger-ui.html
- Receiver Service: http://localhost:8083/swagger-ui.html
- Item Service: http://localhost:8084/swagger-ui.html

## 🔐 Security

The application uses:
- **JWT tokens** for stateless authentication
- **OAuth2** for authorization with roles: DONOR, RECEIVER, ADMIN
- **Role-based access control** at the API Gateway level

## 🧪 Testing

Run tests for each service:
```bash
# User Service
cd user-service && mvn test

# Donor Service
cd donor-service && mvn test

# Receiver Service
cd receiver-service && mvn test

# Item Service
cd item-service && mvn test
```

## 📁 Project Structure

```
Donation_Marketplace/
├── api-gateway/           # Spring Cloud Gateway
├── user-service/          # User management and authentication
├── donor-service/         # Donation item management
├── receiver-service/      # Item browsing and pickup requests
├── item-service/          # Item metadata and storage
├── eureka-server/         # Service discovery
├── docker-compose.yml     # Docker orchestration
└── README.md
```

## 🔧 Configuration

Each service has its own `application.yml` configuration file with:
- Database connections
- JWT settings
- Service discovery settings
- Logging configuration

## 📝 Features

### Core Features
- ✅ User registration and authentication
- ✅ Donation item posting and management
- ✅ Item browsing by category/location
- ✅ Pickup request functionality
- ✅ Role-based access control
- ✅ Global exception handling
- ✅ Comprehensive unit tests

### Security Features
- ✅ JWT-based authentication
- ✅ OAuth2 authorization
- ✅ Password encryption
- ✅ Role-based API access

### Technical Features
- ✅ Microservices architecture
- ✅ Service discovery with Eureka
- ✅ API Gateway with routing
- ✅ MongoDB integration
- ✅ Docker containerization
- ✅ Swagger documentation 