# TalentTrail - AI-Driven Recruitment and Applicant Tracking System

TalentTrail is an applicant tracking system for managing the complete recruitment
and hiring process. It provides role-based access for candidates, HR teams,
interviewers, and administrators.

## Features

- Role-based authentication and protected routes
- Job posting, editing, searching, and filtering
- Candidate job applications and application tracking
- HR dashboard with recruitment analytics
- Interview scheduling and interviewer portal
- Interview scorecards and hiring recommendations
- Candidate stage history and status management
- Seed demo data for quick local setup

## Tech Stack

### Frontend

- React 19
- Vite
- React Router
- Bootstrap 5 and Bootstrap Icons
- Axios
- Recharts

### Backend

- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA and Hibernate
- Spring JDBC
- Jakarta Bean Validation
- Maven
- MySQL 8

## Project Structure

```text
TalentTrail-Using-Advanced-Java/
|-- frontend/  # React and Vite application
|-- backend/   # Spring Boot REST API
`-- README.md
```

## Prerequisites

- Java 21
- Maven 3.9 or a compatible version
- Node.js 20 or later
- MySQL 8
- Git

## Database Setup

Create or configure the MySQL database using the settings in
`backend/src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/talenttrail_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=root
```

Update the username and password if they differ for your MySQL installation.
The backend is configured with `spring.jpa.hibernate.ddl-auto=update`, so
Hibernate creates or updates the required tables after the database is available.

Demo users and sample recruitment data are added automatically when the database
has no existing users.

## Environment Variables

The current project uses values directly in the configuration files:

- Frontend API URL: `http://localhost:8080/api` in `frontend/src/api/axios.js`
- Backend server port: `8080` in `backend/src/main/resources/application.properties`
- MySQL URL, username, and password: values in
  `backend/src/main/resources/application.properties`

For deployment, move these values to environment variables or Spring profiles
and update the Axios base URL to the deployed backend URL.

## Run the Backend

From the repository root:

```powershell
cd backend
.\mvnw.cmd spring-boot:run
```

The backend starts at `http://localhost:8080`. The REST API is available below
`/api`.

## Run the Frontend

Open another terminal from the repository root:

```powershell
cd frontend
npm install
npm run dev
```

Open the URL printed by Vite, normally `http://localhost:5173`.

## Build for Production

### Backend

```powershell
cd backend
.\mvnw.cmd clean package
java -jar target\talenttrail-backend-1.0.0.jar
```

### Frontend

```powershell
cd frontend
npm run build
npm run preview
```

The production frontend files are generated in `frontend/dist`.

## API Notes

The frontend communicates with Spring Boot REST controllers under
`http://localhost:8080/api`. Major feature areas include authentication, users,
jobs, applications, interviews, scorecards, and analytics.

Authentication is currently handled through the application user flow. Passwords
and database credentials are demo configuration values and should be replaced
with secure secrets before production deployment.

## Team

- Dangeti Lalith Venkat Pavan - Frontend, backend, database design, and project integration

## License

This project was developed for the Codegnan project submission and evaluation.
