# Finance Dashboard Backend

A RESTful backend API for a finance dashboard with JWT authentication and role-based access control.

## Tech Stack
- Java 17, Spring Boot 4.x, MySQL 8.0
- Spring Security + JWT (jjwt 0.12.6)
- Spring Data JPA + Hibernate

## How to Run

**1. Clone the repository**
```bash
git clone https://github.com/yourusername/finance-dashboard.git
cd finance-dashboard
```

**2. Create the database**
```sql
CREATE DATABASE finance_dashboarddb;
USE finance_dashboarddb;
INSERT INTO roles (name) VALUES ('ROLE_VIEWER'), ('ROLE_ANALYST'), ('ROLE_ADMIN');
```

**2. Update `application.properties`**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/finance_dashboarddb
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
app.jwt.secret=finance-dashboard-super-secret-key-2024-do-not-share-this
app.jwt.expiration=86400000
server.port=9090
```

**3. Run the application**
```bash
mvn spring-boot:run
```
Tables are auto-created by JPA on first startup.

## API Endpoints

| Method | Endpoint | Access |
|--------|----------|--------|
| POST | /api/auth/register | Public |
| POST | /api/auth/login | Public |
| GET | /api/records | All roles |
| GET | /api/records?type=INCOME&from=2025-01-01&to=2025-12-31 | All roles |
| POST | /api/records | ANALYST, ADMIN |
| PUT | /api/records/{id} | ADMIN |
| DELETE | /api/records/{id} | ADMIN |
| GET | /api/dashboard/summary | ANALYST, ADMIN |
| GET | /api/dashboard/trends?year=2025 | ANALYST, ADMIN |

## Testing Flow

1. Register → `POST /api/auth/register`
2. Login → `POST /api/auth/login` → copy token
3. Add token to all requests → `Authorization: Bearer <token>`
4. To test as ADMIN, promote the user in MySQL:
```sql
DELETE FROM user_roles WHERE user_id = 1;
INSERT INTO user_roles (user_id, role_id) VALUES (1, 3);
```
Then login again to get a fresh token.
