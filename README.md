# SentinelAudit – Secure Enterprise Audit Logger

SentinelAudit is a centralized audit logging application designed to record, store, monitor, and review user activities within an organization.

It helps organizations maintain activity records, track user actions, review changes, and monitor system operations through a centralized dashboard.

## Features

- **User Authentication:** Secure login using JWT-based authentication.
- **Audit Logging:** Records and maintains user activity logs.
- **Activity Monitoring:** Provides a centralized dashboard for reviewing activities.
- **Search and Filtering:** Helps users find relevant audit records.
- **Version History:** Supports reviewing recorded changes.
- **AI Assistant:** Provides audit-related assistance using a retrieval-augmented generation (RAG) workflow when configured.
- **Controlled Registration:** Supports disabling public registration and provisioning accounts through the database.

## Technology Stack

| Component | Technologies |
|---|---|
| Frontend | Next.js, React, TypeScript, Tailwind CSS |
| Backend | Java 21, Spring Boot, Spring Security, Spring Data JPA |
| Database | PostgreSQL |
| Authentication | JWT, BCrypt |
| Build Tools | npm, Gradle |
| AI Integration | Gemini / OpenAI-compatible APIs |

## Project Structure

```text
SentinelAudit/
│
├── frontend/
│   ├── src/
│   ├── public/
│   ├── package.json
│   └── next.config.js
│
├── backend/
│   ├── src/
│   │   ├── main/
│   │   └── test/
│   ├── build.gradle
│   ├── gradlew
│   ├── gradlew.bat
│   ├── Dockerfile
│   └── start-local.ps1
│
├── database/
│
├── README.md
├── README-ENVIRONMENT.md
└── PROTOTYPE_AUDIT.md
```

## System Requirements

Install the following before running the application:

- Windows 10/11 or Linux
- Node.js LTS and npm
- Java JDK 21
- PostgreSQL
- VS Code or IntelliJ IDEA
- Chrome, Edge, or another modern browser

## Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/Rahulkagita/SENTINEL-AUDIT-final.git
cd SENTINEL-AUDIT-final
```

### 2. Database Setup

Install and start PostgreSQL.

Create the application database:

```sql
CREATE DATABASE sentinelaudit;
```

The backend uses Spring Data JPA and Hibernate to manage the database schema.

### 3. Backend Configuration

Create a file named `.env.local` inside the `backend/` directory.

Add the following configuration:

```env
JWT_SECRET=<YOUR_BASE64_SECRET>
DATABASE_URL=jdbc:postgresql://localhost:5432/sentinelaudit
DATABASE_USERNAME=postgres
DATABASE_PASSWORD=<YOUR_POSTGRES_PASSWORD>
REGISTRATION_ENABLED=false
CORS_ALLOWED_ORIGINS=http://localhost:3000
```

Generate a secure JWT secret using PowerShell:

```powershell
$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
$bytes = New-Object byte[] 64
$rng.GetBytes($bytes)
$secret = [Convert]::ToBase64String($bytes)
$rng.Dispose()
$secret
```

Copy the generated value into `JWT_SECRET`.

Keep the same secret between local restarts. Never commit or share environment files or secrets.

### 4. Start the Backend

On Windows, open PowerShell:

```powershell
cd backend
.\start-local.ps1
```

The script loads the backend environment configuration and starts Spring Boot.

Backend URL:

```text
http://localhost:8080
```

For Linux/macOS, configure the required environment variables and run:

```bash
cd backend
./gradlew bootRun
```

### 5. Frontend Setup

Open another terminal:

```bash
cd frontend
npm install
npm run dev
```

Open the application:

```text
http://localhost:3000
```

The frontend uses the Next.js API proxy configuration. For local development, the proxy target defaults to `http://localhost:8080`. Configure `API_PROXY_TARGET` when using a different backend address.

## Running the Complete Application

Start the application in this order:

1. Start PostgreSQL.
2. Start the Spring Boot backend.
3. Start the Next.js frontend.
4. Open `http://localhost:3000`.
5. Sign in using an existing account.

Both frontend and backend must be running for the complete local application to work.

## User Authentication and Account Management

SentinelAudit supports JWT-based authentication and BCrypt password verification.

Public registration can be disabled using:

```env
REGISTRATION_ENABLED=false
```

When disabled:
- Public registration is unavailable.
- The frontend displays a message asking users to contact the administrator.
- Existing users can still sign in.
- Accounts must be provisioned by a trusted operator.

### Administrator-Managed Account Creation

The current implementation does not include a dedicated administrator account-creation API or dashboard.

When public registration is disabled, a trusted operator can create accounts directly in PostgreSQL.

**Important:** Passwords must be stored as BCrypt hashes, never as plain-text values.

The login service verifies passwords using Spring Security's `PasswordEncoder.matches()`.

For account provisioning instructions and BCrypt hash generation, see [README-ENVIRONMENT.md](README-ENVIRONMENT.md).

> Role-based administrator authorization for a dedicated account-creation endpoint is not currently implemented. Do not expose such an endpoint without server-side ADMIN role checks.

## AI Assistant Configuration

SentinelAudit includes an optional AI Assistant based on a RAG workflow.

It can use supported model providers such as:

- Google Gemini
- OpenAI-compatible APIs

The assistant uses a curated knowledge corpus and supported read-only database queries.

AI functionality requires appropriate provider configuration. Without a configured provider, the rest of the application remains available.

See [README-ENVIRONMENT.md](README-ENVIRONMENT.md) for the complete assistant configuration.

## Application URLs

| Component | Local Address |
|---|---|
| Frontend | http://localhost:3000 |
| Backend | http://localhost:8080 |
| PostgreSQL | localhost:5432 |

## Build Commands

### Frontend

```bash
cd frontend
npm run build
```

### Backend

Windows:

```powershell
cd backend
.\gradlew.bat clean build
```

Linux/macOS:

```bash
cd backend
./gradlew clean build
```

The backend JAR is generated inside:

```text
backend/build/libs/
```

## Deployment

The application can be deployed using separate frontend and backend hosting services.

- **Frontend:** Vercel
- **Backend:** Railway
- **Database:** Railway PostgreSQL or another supported PostgreSQL provider

Production environment variables must be configured through the hosting platforms. Never upload local `.env` files or secrets to GitHub.

See [README-ENVIRONMENT.md](README-ENVIRONMENT.md) for environment configuration details.

## Security Notes

- JWT authentication protects secured API endpoints.
- BCrypt is used for password verification.
- Public registration can be disabled.
- Sensitive configuration is maintained through environment variables.
- AI provider keys must remain backend-only.
- Database credentials and JWT secrets must never be committed to the repository.
- Administrator-specific authorization must be implemented before exposing administrator-only operations.

## Documentation

| Document | Description |
|---|---|
| [README-ENVIRONMENT.md](README-ENVIRONMENT.md) | Environment variables, configuration, account provisioning, and troubleshooting |
| [PROTOTYPE_AUDIT.md](PROTOTYPE_AUDIT.md) | Prototype and audit documentation |

## Conclusion

SentinelAudit combines a Next.js frontend, Spring Boot backend, and PostgreSQL database to provide a centralized audit logging and activity monitoring platform. Its authentication, audit management, version history, and optional AI-assisted functionality support organizational activity tracking and review.