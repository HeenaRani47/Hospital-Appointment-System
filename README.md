Hospital Appointment System

Project Overview

Hospital Appointment System is a web-based application developed using Java and Spring Boot. It helps manage patients, doctors, and hospital appointments.

Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- MySQL Database
- Maven
- Postman
- IntelliJ IDEA

Features

- Add Patient
- View All Patients
- Add Doctor
- View All Doctors
- Book Appointment
- View All Appointments
- View Appointment by ID
- Prevent Duplicate Appointment Booking

API Endpoints

Method| Endpoint| Description
POST| /patients/add| Add Patient
GET| /patients/all| Get All Patients
POST| /doctors/add| Add Doctor
GET| /doctors/all| Get All Doctors
POST| /appointments/book| Book Appointment
GET| /appointments/all| Get All Appointments
GET| /appointments/{id}| Get Appointment by ID

Database

MySQL is used to store patient, doctor, and appointment information.

How to Run

1. Open the project in IntelliJ IDEA.
2. Configure MySQL database connection.
3. Run HospitalappointmentApplication.java.
4. Test APIs using Postman.

Author

Developed as a Hospital Appointment System project.