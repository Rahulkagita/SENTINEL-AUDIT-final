SentinelAudit – Secure Enterprise Audit Logger

1. About the Application

SentinelAudit is a centralized audit logging application that records, stores and monitors user activities within an organization.

It helps administrators maintain audit records, track user actions, review changes and monitor system activities from a single dashboard.

What the Application Does

- Records and manages user activities.
- Provides user authentication.
- Maintains centralized audit logs.
- Displays audit records through an administrator dashboard.
- Supports searching and filtering audit records.
- Provides version history to review recorded changes.
- Includes an AI Assistant interface for audit-related assistance.

---

2. Technology Stack

Frontend

- Next.js
- React
- TypeScript
- Tailwind CSS

Backend

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Gradle

Database

- PostgreSQL

---

3. System Requirements

Install the following software before running the application:

Software| Requirement
Operating System| Windows 10/11 or Linux
Node.js| LTS version
npm| Included with Node.js
Java JDK| 21
PostgreSQL| Installed and running
IDE| VS Code / IntelliJ IDEA
Browser| Chrome / Edge

---

4. Project Structure

SentinelAudit/
│
├── frontend/
│   ├── src/
│   ├── public/
│   ├── package.json
│   ├── next.config.*
│   └── .env.local
│
├── backend/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       └── resources/
│   ├── build.gradle
│   ├── settings.gradle
│   ├── gradlew
│   └── gradlew.bat
│
└── README.md

---

5. Frontend Setup

Step 1: Install Dependencies

Open the terminal inside the frontend folder.

cd frontend
npm install

Step 2: Configure Environment Variables

Create a ".env.local" file inside the frontend folder.

NEXT_PUBLIC_API_BASE_URL=http://localhost:8080/api
NEXT_PUBLIC_APP_ENV=development

Step 3: Start Frontend

npm run dev

Open the application:

http://localhost:3000

---

6. Backend Setup

Step 1: Install Java

Install Java JDK 21 and verify:

java -version

Step 2: Configure PostgreSQL

Install PostgreSQL and start the PostgreSQL server.

Create a database named:

CREATE DATABASE sentinelaudit;

Step 3: Configure Database Environment Variables

Configure the following variables for the backend:

DATABASE_URL=jdbc:postgresql://localhost:5432/sentinelaudit
DATABASE_USERNAME=postgres
DATABASE_PASSWORD=your_postgresql_password

Replace the password with your actual PostgreSQL password.

Step 4: Navigate to Backend

cd backend

Step 5: Start Spring Boot Backend

On Windows:

.\gradlew.bat bootRun

On Linux:

./gradlew bootRun

The backend will start at:

http://localhost:8080

---

7. Running the Complete Application

Follow these steps:

1. Start the PostgreSQL database.
2. Open the backend folder in IntelliJ IDEA.
3. Configure the database environment variables.
4. Run the Spring Boot backend.
5. Open the frontend folder in VS Code.
6. Install dependencies using "npm install".
7. Start the frontend using "npm run dev".
8. Open "http://localhost:3000" in your browser.

Make sure both frontend and backend are running simultaneously.

---

8. Application Access

Component| Local URL
Frontend| http://localhost:3000
Backend| http://localhost:8080
PostgreSQL| localhost:5432

---

9. Build Commands

Frontend Production Build

npm run build

Backend Build

.\gradlew.bat clean build

The backend executable JAR is generated inside:

backend/build/libs/

---

10. Database Configuration

The application uses PostgreSQL to store and manage application data and audit records.

The backend connects to PostgreSQL through Spring Data JPA and Hibernate.

The database schema is managed through the application's JPA configuration.

---

11. Conclusion

SentinelAudit provides a centralized platform for recording and managing organizational activities. It combines a Next.js frontend, Spring Boot backend and PostgreSQL database to support audit logging, activity monitoring and administrative management.