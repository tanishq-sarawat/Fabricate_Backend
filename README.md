# LinkFactory Backend

LinkFactory is a manufacturing-sourcing and discovery platform.

## Directory Structure

```
backend/ (Root Workspace)
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── linkfactory/
│   │   │           ├── LinkFactoryApplication.java     # Main entry point
│   │   │           │
│   │   │           ├── core/                           # Shared Infrastructure
│   │   │           │   ├── config/                     # SecurityConfig, CorsConfig, JacksonConfig
│   │   │           │   ├── exception/                  # GlobalExceptionHandler, CustomExceptions
│   │   │           │   └── util/                       # JwtUtil, Constants
│   │   │           │
│   │   │           └── modules/                        # Business Feature Modules
│   │   │               ├── identity/                   # Auth, Users & Account Profiles
│   │   │               │   ├── controller/             # AuthController
│   │   │               │   ├── model/                  # User.java, Role.java
│   │   │               │   ├── repository/             # UserRepository
│   │   │               │   └── service/                # UserService
│   │   │               │
│   │   │               ├── marketplace/                # Factory Discovery & JSONB Search
│   │   │               │   ├── controller/             # MarketplaceController
│   │   │               │   ├── model/                  # Manufacturer.java
│   │   │               │   ├── repository/             # ManufacturerRepository
│   │   │               │   └── service/                # MarketplaceService
│   │   │               │
│   │   │               └── sourcing/                   # RFQs, Bidding & Communications
│   │   │                   ├── controller/             # RfqController
│   │   │                   ├── model/                  # Rfq.java, Quote.java
│   │   │                   ├── repository/             # RfqRepository
│   │   │                   └── service/                # RfqService
│   │   │
│   │   └── resources/
│   │       ├── application.properties                  # DB configuration, JWT keys, Port settings
│   │       └── db/migration/                           # Flyway/Liquibase SQL scripts
│   └── test/                                           # Unit and Integration tests
├── pom.xml                                             # Backend dependencies
└── README.md
```

## Running the Application

To run the application locally, run the following Maven command:

```bash
./mvnw spring-boot:run
```
