# 🏥 Smart Clinic Queue System

A Spring Boot-based Smart Clinic Queue System that enables patients to book appointments, doctors to manage appointments, and administrators to monitor clinic operations efficiently.

---

## 📖 Project Overview

The Smart Clinic Queue System is a healthcare management application designed to simplify appointment scheduling and queue management in clinics. The system provides secure authentication using JWT, role-based access control, appointment booking, patient management, doctor management, and queue handling.

---

## 🚀 Features

### 👤 Authentication
- User Registration
- User Login
- JWT Authentication
- Role-Based Authorization
- Password Encryption using BCrypt

### 👨‍⚕️ Doctor Module
- Create Doctor Profile
- View Doctor Details
- Update Doctor Availability
- Department-wise Doctor Search

### 🧑 Patient Module
- Create Patient Profile
- View Patient Details
- Update Patient Information

### 📅 Appointment Module
- Book Appointment
- View Patient Appointments
- View Doctor Appointments
- View All Appointments
- Cancel Appointment

### 📋 Queue Module
- Queue Management
- Priority Queue Handling
- Patient Search
- Queue Status Tracking

### 📊 Additional Features
- Pagination
- Exception Handling
- Email Notification Support
- RESTful API
- H2 Database Integration

---

# 🛠 Technologies Used

| Technology | Version |
|------------|----------|
| Java | 17+ |
| Spring Boot | 3.x |
| Spring Security | Latest |
| Spring Data JPA | Latest |
| Hibernate | Latest |
| H2 Database | Latest |
| Maven | Latest |
| JWT | Latest |
| Lombok | Latest |

---

# 📂 Project Structure

```
SmartClinicQueueSystem
│
├── src
│   ├── controller
│   ├── service
│   ├── repository
│   ├── entity
│   ├── dto
│   ├── config
│   ├── security
│   ├── exception
│   ├── enums
│   └── dsa
│
├── pom.xml
├── mvnw
├── mvnw.cmd
├── application.properties
└── README.md
```

---

# 🏗 System Architecture

```
Client
   │
   ▼
REST API (Controller)
   │
   ▼
Service Layer
   │
   ▼
Repository Layer
   │
   ▼
H2 Database
```

---

# 🔐 Authentication

The application uses **JWT (JSON Web Token)** authentication.

After login, a JWT token is generated.

Example:

```
Authorization: Bearer <JWT_TOKEN>
```

---

# 📌 API Endpoints

## Authentication

| Method | Endpoint |
|---------|----------|
| POST | /api/auth/register |
| POST | /api/auth/login |

---

## Doctors

| Method | Endpoint |
|---------|----------|
| POST | /api/doctors |
| GET | /api/doctors |
| GET | /api/doctors/{doctorId} |
| GET | /api/doctors/user/{userId} |
| PUT | /api/doctors/{doctorId}/availability |

---

## Patients

| Method | Endpoint |
|---------|----------|
| PUT | /api/patients/{userId} |
| GET | /api/patients/user/{userId} |

---

## Appointments

| Method | Endpoint |
|---------|----------|
| POST | /api/appointments/book/{userId} |
| GET | /api/appointments/patient/{userId} |
| GET | /api/appointments/doctor/{doctorId} |
| GET | /api/appointments/all |
| DELETE | /api/appointments/{appointmentId}/cancel/{userId} |

---

# 📷 Screenshots

Add your screenshots inside the `screenshots` folder.

Example:

```
screenshots/

<img width="333" height="303" alt="image" src="https://github.com/user-attachments/assets/2c081122-f9f4-43dc-8c4b-c4a1aefdc02e" />


<img width="544" height="267" alt="image" src="https://github.com/user-attachments/assets/023586e8-79a1-477e-954a-a42018961fb7" />


<img width="653" height="256" alt="image" src="https://github.com/user-attachments/assets/8506a933-be3b-4525-ab18-e6e800815608" />


<img width="517" height="220" alt="image" src="https://github.com/user-attachments/assets/efa92f38-2f6b-4267-a316-f9ac112b778a" />


<img width="524" height="217" alt="image" src="https://github.com/user-attachments/assets/bef43952-1cce-415b-b2a5-7334e513690d" />


<img width="497" height="192" alt="image" src="https://github.com/user-attachments/assets/d5ae3881-db19-4a54-af52-d4da921181cc" />


<img width="492" height="171" alt="image" src="https://github.com/user-attachments/assets/674b9b19-5e68-48c3-abbe-1561731d443f" />


<img width="523" height="163" alt="image" src="https://github.com/user-attachments/assets/560ee581-960c-4389-8b69-b53a99920fee" />


<img width="998" height="194" alt="image" src="https://github.com/user-attachments/assets/a8106270-3a3a-4c84-a52b-9fce8e84edc1" />

```

---

# 💻 How to Run

## Clone Repository

```bash
git clone https://github.com/Rohith1507496/SmartClinicQueueSystem.git
```

---

## Open Project

Open the project using:

- VS Code
- IntelliJ IDEA
- Eclipse

---

## Run the Project

```bash
mvn spring-boot:run
```

or

```bash
./mvnw spring-boot:run
```

---

## Open Browser

```
http://localhost:8080
```

---

## H2 Database

```
http://localhost:8080/h2-console
```

Database URL

```
jdbc:h2:mem:clinicdb
```

Username

```
sa
```

Password

```
(leave empty)
```

---

# 📚 Data Structures Used

- Queue
- Priority Queue
- Binary Search
- Merge Sort

---

# 🔒 Security

- JWT Authentication
- BCrypt Password Encoding
- Role-Based Access Control
- Spring Security

---

# 🚀 Future Enhancements

- Admin Dashboard
- Email Verification
- SMS Notifications
- Payment Integration
- Online Consultation
- Medical History Upload
- Report Generation
- Doctor Availability Calendar
- Dashboard Analytics

---

# 👨‍💻 Author

**S. Rohith**

B.Tech Information Technology

AAA College of Engineering and Technology

Virudhunagar, Tamil Nadu

GitHub:
https://github.com/Rohith1507496

---

# 📜 License

This project is developed for educational and academic purposes.

---

# ⭐ If you like this project

Please consider giving this repository a ⭐ on GitHub.
