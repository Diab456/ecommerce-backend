# E-Commerce Backend API

A modern, scalable e-commerce backend built with Spring Boot 4 and Java 21, following Clean Architecture and Domain-Driven Design principles.

## 🚀 Features

- **User Management**: Registration, authentication, profile management
- **Product Catalog**: CRUD operations, search, categories
- **Shopping Cart**: Add/remove items, update quantities
- **Order Management**: Create orders, track status, order history
- **Payment Integration**: Stripe payment processing
- **Email Notifications**: Order confirmations, shipping updates
- **Caching**: Redis for improved performance
- **Security**: JWT-based authentication, role-based access control
- **API Documentation**: OpenAPI/Swagger UI

## 🛠️ Tech Stack

- **Java 21**
- **Spring Boot 4.0.2**
- **PostgreSQL** - Primary database
- **Redis** - Caching layer
- **JWT** - Authentication
- **Stripe** - Payment processing
- **Docker** - Containerization
- **Maven** - Build tool

## 📋 Prerequisites

- Java 21+
- Maven 3.8+
- Docker & Docker Compose
- PostgreSQL 15+
- Redis 7+

## 🔒 Security Measures
- **Environment Isolation**: Sensitive data is managed via environment variables (never hardcoded).
- **Password Hashing**: BCrypt hashing for secure user credential storage.
- **Stateless Auth**: JWT implementation with secure signing keys.
- **Input Validation**: Strict validation for all API endpoints to prevent injection.
## 🏃 Quick Start

### 1. Clone the repository
```bash
git clone https://github.com/Diab456/ecommerce-backend.git
cd ecommerce-backend
```

### 2. Set up environment variables
```bash
cp .env.example .env
# Edit .env with your configuration
```

### 3. Start infrastructure with Docker
```bash
cd docker
docker-compose up -d
```

### 4. Run the application
```bash
mvn spring-boot:run
```

### 5. Access the application

- API: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui.html
- API Docs: http://localhost:8080/api-docs

## 🗄️ Database Schema

The application uses Flyway for database migrations. Migrations are automatically applied on startup.

## 🔐 Authentication

### Register
```bash
POST /api/auth/register
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john@example.com",
  "password": "SecurePassword123!"
}
```

### Login
```bash
POST /api/auth/login
Content-Type: application/json

{
  "email": "john@example.com",
  "password": "SecurePassword123!"
}
```

## 📚 API Documentation

Full API documentation is available at `/swagger-ui.html` when the application is running.

## 🏗️ Architecture

This project follows **Hexagonal Architecture** (Ports and Adapters) with **Domain-Driven Design**:
```
src/main/java/
├── domain/           # Business logic
├── application/      # Use cases & DTOs
├── infrastructure/   # External adapters
└── api/             # REST controllers
```

## 🧪 Testing
```bash
# Run all tests
mvn test

# Run with coverage
mvn test jacoco:report
```

## 🐳 Docker Deployment
```bash
# Build image
docker build -t ecommerce-backend .

# Run container
docker run -p 8080:8080 ecommerce-backend
```

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License.

## 📧 Contact

Mohamed Magdy Diab - mohamedmagdymohameddiab@gmail.com

Project Link: https://github.com/Diab456/ecommerce-backend