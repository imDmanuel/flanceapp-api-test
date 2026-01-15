# Wallet Management API

A RESTful API for managing digital wallets, bank accounts, and transactions with support for multiple payment gateways.

## Features

- **Wallet Management**: Create and manage digital wallets with email and phone number
- **Bank Account Linking**: Link multiple bank accounts to a wallet
- **Wallet Funding**: Fund wallets through supported payment gateways (Paystack, Flutterwave)
- **Transaction History**: Track all wallet transactions with timestamps
- **Payment Gateway Integration**: Extensible payment gateway system supporting multiple providers

## Tech Stack

- **Java 17**
- **Spring Boot 3.5.3**
- **Spring Data JPA** - Database persistence
- **H2 Database** - In-memory database (for development)
- **Lombok** - Reduces boilerplate code
- **Maven** - Dependency management

## Prerequisites

- Java 17 or higher
- Maven 3.6+ (or use the included Maven Wrapper)

## Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd design-test
```

### 2. Build the Project

```bash
# Using Maven Wrapper (recommended)
./mvnw clean install

# Or using Maven directly
mvn clean install
```

### 3. Run the Application

```bash
# Using Maven Wrapper
./mvnw spring-boot:run

# Or using Maven directly
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 4. Access H2 Console (Optional)

The H2 database console is available at: `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (leave empty)

## API Endpoints

### Base URL

```
http://localhost:8080
```

### 1. Create Wallet

Create a new wallet for a user.

**POST** `/wallets`

**Request Body:**

```json
{
  "email": "user@example.com",
  "phoneNo": "+1234567890"
}
```

**Response:**

```json
{
  "id": 1,
  "email": "user@example.com",
  "phoneNo": "+1234567890",
  "balance": 0.0,
  "bankAccounts": [],
  "transactions": []
}
```

### 2. Get Wallet by Email

Retrieve wallet information by email address.

**GET** `/wallets/{email}`

**Example:** `GET /wallets/user@example.com`

### 3. Link Bank Account

Link a bank account to a wallet.

**POST** `/wallets/{walletId}/banks`

**Request Body:**

```json
{
  "accountNo": "1234567890",
  "accouneName": "John Doe",
  "bankName": "First Bank"
}
```

**Response:**

```json
{
  "id": 1,
  "accountNo": "1234567890",
  "accountName": "John Doe",
  "bankName": "First Bank"
}
```

### 4. Get Bank Accounts

Retrieve all bank accounts linked to a wallet.

**GET** `/wallets/{walletId}/banks`

**Response:**

```json
[
  {
    "id": 1,
    "accountNo": "1234567890",
    "accountName": "John Doe",
    "bankName": "First Bank"
  }
]
```

### 5. Fund Wallet

Fund a wallet using a linked bank account and payment gateway.

**POST** `/wallets/{walletId}/fund`

**Request Body:**

```json
{
  "accountNo": "1234567890",
  "paymentGateway": "PAYSTACK",
  "amount": 1000.0
}
```

**Supported Payment Gateways:**

- `PAYSTACK`
- `FLUTTERWAVE`

**Response:**

```json
{
  "id": 1,
  "amount": 1000.0,
  "paymentGateway": "PAYSTACK",
  "type": "CREDIT",
  "createdAt": "2026-01-14T17:57:04"
}
```

### 6. Get Transactions

Retrieve all transactions for a wallet.

**GET** `/wallets/{walletId}/transactions`

**Response:**

```json
[
  {
    "id": 1,
    "amount": 1000.0,
    "paymentGateway": "PAYSTACK",
    "type": "CREDIT",
    "createdAt": "2026-01-14T17:57:04"
  }
]
```

## Example Usage

### Complete Flow Example

1. **Create a wallet:**

```bash
POST http://localhost:8080/wallets
Content-Type: application/json

{
  "email": "test@example.com",
  "phoneNo": "+1234567890"
}
```

2. **Get wallet details:**

```bash
GET http://localhost:8080/wallets/test@example.com
```

3. **Link a bank account:**

```bash
POST http://localhost:8080/wallets/1/banks
Content-Type: application/json

{
  "accountNo": "9876543210",
  "accouneName": "Jane Smith",
  "bankName": "Access Bank"
}
```

4. **Fund the wallet:**

```bash
POST http://localhost:8080/wallets/1/fund
Content-Type: application/json

{
  "accountNo": "9876543210",
  "paymentGateway": "FLUTTERWAVE",
  "amount": 5000.00
}
```

5. **View transactions:**

```bash
GET http://localhost:8080/wallets/1/transactions
```

6. **View linked bank accounts:**

```bash
GET http://localhost:8080/wallets/1/banks
```

## Testing the API

The project includes an HTTP client file (`wallet-api.http`) that you can use with:

- **IntelliJ IDEA / WebStorm** - Built-in HTTP client
- **VS Code** - REST Client extension
- **JetBrains HTTP Client** - Standalone tool

Simply open `wallet-api.http` in your IDE and execute the requests.

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/imdmanuel/design_test/
│   │       ├── config/          # Configuration classes
│   │       ├── controller/      # REST controllers
│   │       ├── dto/             # Data Transfer Objects
│   │       ├── exception/       # Exception handlers
│   │       ├── model/           # Entity models
│   │       ├── payment/         # Payment gateway interfaces/implementations
│   │       ├── repository/     # JPA repositories
│   │       └── service/         # Business logic
│   └── resources/
│       └── application.properties
└── test/
    └── java/
```

## Database Schema

### Wallet

- `id` (Long) - Primary key
- `email` (String) - Unique email address
- `phoneNo` (String) - Phone number
- `balance` (BigDecimal) - Current wallet balance

### BankAccount

- `id` (Long) - Primary key
- `accountNo` (String) - Bank account number
- `accountName` (String) - Account holder name
- `bankName` (String) - Bank name
- `wallet_id` (Long) - Foreign key to Wallet

### Transaction

- `id` (Long) - Primary key
- `amount` (BigDecimal) - Transaction amount
- `paymentGateway` (String) - Payment gateway used
- `type` (Enum) - CREDIT or DEBIT
- `createdAt` (LocalDateTime) - Transaction timestamp
- `wallet_id` (Long) - Foreign key to Wallet
- `bank_account_id` (Long) - Foreign key to BankAccount

## Configuration

The application uses H2 in-memory database by default. Configuration can be modified in `src/main/resources/application.properties`:

```properties
# Server Configuration
server.port=8080

# Database Configuration (H2)
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.username=sa
spring.datasource.password=

# H2 Console
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## Payment Gateways

The system supports multiple payment gateways through a pluggable architecture:

- **Paystack** - Implemented via `PaystackGateway`
- **Flutterwave** - Implemented via `FlutterwaveGateway`

To add a new payment gateway:

1. Implement the `PaymentGateway` interface
2. Register it in `AppConfig.java`

## Error Handling

The API returns JSON error responses for:

- Validation errors (400 Bad Request)
- Resource not found (404 Not Found)
- Server errors (500 Internal Server Error)

Example error response:

```json
{
  "message": "Validation failed: {email=Email must be valid}"
}
```

Note: All error responses follow a simple format with only a `message` field. The HTTP status code is returned in the response headers.

## Validation Rules

- **Email**: Must be a valid email format and unique
- **Phone Number**: Required, non-blank
- **Account Number**: Required, non-blank
- **Account Name**: Required, non-blank
- **Bank Name**: Required, non-blank
- **Amount**: Required, must be positive
- **Payment Gateway**: Required, must be one of: PAYSTACK, FLUTTERWAVE

## Development

### Running Tests

```bash
./mvnw test
```

### Building for Production

```bash
./mvnw clean package
```

The JAR file will be created in `target/design-test-0.0.1-SNAPSHOT.jar`

### Running the JAR

```bash
java -jar target/design-test-0.0.1-SNAPSHOT.jar
```

## License

This project is a demo/test project.

## Author

Imdmanuel Design Test
