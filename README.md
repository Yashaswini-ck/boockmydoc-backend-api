# BookMyDOC Backend API

A REST API built using Java Spring Boot and PostgreSQL to manage doctors, patients, and doctor appointments.

## Tech Stack

- Java 23
- Spring Boot 3.5.16
- Maven
- PostgreSQL 18
- Spring Data JPA
- JUnit 5 and Mockito

## Features

- View all doctors.
- Filter doctors by specialty.
- View doctor details by ID.
- Book appointments for patients.
- View appointments by patient ID.
- Cancel appointments without deleting records.
- Validate appointment details and future appointment times.
- Prevent double booking of the same doctor and time slot.
- Return consistent JSON error responses.

## Project Structure

```text
src/main/java/com/bookmydoc/
├── controller/
├── dto/
├── entity/
├── exception/
├── repository/
├── service/
├── DataSeeder.java
└── BookmydocApplication.java

src/main/resources/
├── application.properties
└── schema.sql

src/test/java/
└── com/bookmydoc/service/
    └── AppointmentServiceTest.java
```

## Database

Database name: `bookmydoc`

The application uses three main tables:

- **doctors:** Stores doctor name, specialty, consultation fee, and experience.
- **patients:** Stores patient name, phone number, and email.
- **appointments:** Stores doctor, patient, appointment date and time, status, and creation timestamp.

Primary keys and foreign keys maintain relationships between tables. Indexes are used to support appointment queries.

The application seeds the database with 5 doctors and 3 patients when the tables are empty.

## Prerequisites

- Java 17 or later
- PostgreSQL
- Maven (Maven Wrapper is included)
- Git

## Configuration

Set the database environment variables in PowerShell:

```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/bookmydoc"
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="your_local_password"
```

Replace `your_local_password` with your local PostgreSQL password.

A `.env.example` file is provided as a configuration reference. Never commit your actual database password.

## Run the Application

1. Clone the repository:

```bash
git clone https://github.com/Yashaswini-ck/boockmydoc-backend-api.git
```

2. Open the project directory:

```bash
cd boockmydoc-backend-api
```

3. Set the database environment variables as described above.

4. Run the application:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs at:

`http://localhost:8081`

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/doctors` | Get all doctors |
| GET | `/doctors?specialty=Cardiology` | Filter doctors by specialty |
| GET | `/doctors/{id}` | Get doctor by ID |
| POST | `/appointments` | Book an appointment |
| GET | `/appointments?patientId=1` | Get appointments by patient |
| DELETE | `/appointments/{id}` | Cancel an appointment |

### Book an Appointment

**POST** `/appointments`

Request body:

```json
{
  "doctorId": 1,
  "patientId": 2,
  "appointmentTime": "2027-01-05T10:30:00"
}
```

### Get Appointments

**GET** `/appointments?patientId=1`

### Cancel an Appointment

**DELETE** `/appointments/1`

Cancellation updates the appointment status to `CANCELLED`. It does not physically delete the record.

## Double Booking Prevention

The application checks whether a doctor already has a booked appointment at the requested time.

To protect against simultaneous booking requests, PostgreSQL enforces a partial unique index:

```sql
CREATE UNIQUE INDEX IF NOT EXISTS uq_active_doctor_slot
ON appointments (doctor_id, appointment_time)
WHERE status = 'BOOKED';
```

This database constraint prevents two active appointments from being created for the same doctor and time slot, even when requests arrive concurrently.

Cancelled appointments are excluded from the index, so their time slots can be booked again.

Database constraint violations are handled and returned as HTTP `409 Conflict`.

## Validation and Error Handling

The API validates:

- Required request fields.
- Whether the doctor exists.
- Whether the patient exists.
- Whether the appointment time is in the future.
- Whether the requested doctor slot is already booked.

A global exception handler provides consistent JSON error responses.

| Status Code | Meaning |
|---|---|
| 200 | Successful request |
| 201 | Appointment created |
| 400 | Invalid request |
| 404 | Resource not found |
| 409 | Appointment slot conflict |

## Unit Tests

The project includes tests for:

1. Successful appointment booking.
2. Rejecting double booking.
3. Rejecting appointments in the past.

Run tests using:

```powershell
.\mvnw.cmd test
```

All 3 appointment service unit tests passed during development.

## Assumptions and Future Improvements

- Appointment times are stored using `LocalDateTime`.
- A cancelled appointment can be booked again.
- The application uses PostgreSQL as its database.
- Future improvements could include API documentation using Swagger, pagination, and appointment availability endpoints.

