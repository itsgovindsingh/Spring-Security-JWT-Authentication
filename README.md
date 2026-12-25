# Spring Security JWT Authentication 🔐

### Java 21 | Spring Boot 3 | Spring Security 6 | JWT | JPA

A backend authentication starter demonstrating stateless JWT authentication, BCrypt password hashing, and role-based authorization.

## Features

- User registration and login
- JWT access token generation and validation
- Stateless Spring Security filter chain
- BCrypt password hashing
- Role-based authorization (`USER`, `ADMIN`)
- Request validation and duplicate-email handling
- H2 in-memory database for local learning
- Actuator health endpoint

## Technology stack

- Java 21
- Spring Boot 3.4.5
- Spring Security
- JJWT 0.12.6
- Spring Data JPA
- H2 Database
- Maven

## Run locally

Prerequisites: JDK 21 and Maven 3.9+.

```bash
mvn clean test
mvn spring-boot:run
```

Application URL: `http://localhost:8080`

## API endpoints

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/register` | Public |
| POST | `/api/auth/login` | Public |
| GET | `/api/profile` | Authenticated |
| GET | `/api/admin/dashboard` | ADMIN role only |
| GET | `/actuator/health` | Public |

### Register

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"email":"govind@example.com","password":"StrongPass123"}'
```

The response contains an access token. Copy its `accessToken` value.

### Login

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"govind@example.com","password":"StrongPass123"}'
```

### Call a protected endpoint

Replace `<JWT_TOKEN>` with the token returned by register or login.

```bash
curl http://localhost:8080/api/profile \
  -H "Authorization: Bearer <JWT_TOKEN>"
```

### Admin endpoint

```bash
curl http://localhost:8080/api/admin/dashboard \
  -H "Authorization: Bearer <JWT_TOKEN>"
```

A newly registered user has the `USER` role and receives `403 Forbidden` from the admin endpoint. This is intentional. For local role testing, update the user's role in the H2 database to `ADMIN`, then log in again to obtain a token with the updated authority.

## Configuration

The sample has a development-only fallback JWT signing key so it can run locally. Never use that key in a deployed environment. Supply a securely generated Base64-encoded secret using the `JWT_SECRET` environment variable.

Example (PowerShell):

```powershell
$env:JWT_SECRET = "<your-secure-base64-secret>"
mvn spring-boot:run
```

Use a randomly generated key of at least 256 bits for HS256. Keep secrets out of source control and rotate them according to your security policy.

## Project structure

```text
src/main/java/com/govind/auth/
├── api/
│   └── ProfileController.java
├── auth/
│   └── AuthController.java
├── security/
│   ├── JwtAuthenticationFilter.java
│   ├── JwtService.java
│   └── SecurityConfig.java
└── user/
    ├── AppUser.java
    ├── CustomUserDetailsService.java
    ├── Role.java
    └── UserRepository.java
```

## Security notes

This is an educational starter, not a complete production identity platform. Before production, add refresh-token lifecycle and revocation, rate limiting, audit logging, generic authentication error handling, database migrations, HTTPS, secret management, and integration/security tests. The H2 database is in-memory and resets when the application restarts.

## Author

**Govind Kr Singh**  
Senior Software Engineer | Java Backend Developer

- GitHub: https://github.com/itsgovindsingh
- Blog: https://itsgovindblog.blogspot.com/

## License

No license has been selected. Unless a license is added, default copyright rules apply.
