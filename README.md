Hospital Management System

A Microservices-based Hospital Management System built using Java 21, Spring Boot, Spring Cloud, MySQL, Apache Kafka, Docker, and Eureka Service Discovery.

The application demonstrates a modern distributed architecture with independent services communicating through REST APIs using OpenFeign and event-driven communication using Apache Kafka
                    
                                        
Backend: Java 21,Spring Boot 4.1,Spring Data JPA,Hibernate ORM,Spring Validation

Microservices & Cloud: Spring Cloud,Eureka Discovery Server,Spring Cloud Gateway,OpenFeign,Spring Cloud LoadBalancer

Messaging:Apache Kafka,Event-Driven Architecture

Database:MySQL 8

DevOps & Tools:Docker,Maven,Postman,Git,GitHub

Microservices : API Gateway	8080 ,Patient Service	8081 ,Doctor Service	8082 ,Appointment Service	8083 ,Notification Service	8084

Eureka Server	8762 ,Kafka	9092
<img width="1357" height="670" alt="Eureka Server" src="https://github.com/user-attachments/assets/54e54c3e-3050-44ae-b3a7-e680f278bad3" />


Features: 
Patient Service
Create Patient
Get Patient by ID
Get All Patients
Update Patient
Delete Patient
Doctor Service
Create Doctor
Get Doctor by ID
Get All Doctors
Update Doctor
Delete Doctor
Appointment Service
Book Appointment
Validate Patient using OpenFeign
Validate Doctor using OpenFeign
Store Appointment Details
Publish Appointment Events to Kafka
Notification Service
Consume Appointment Events from Kafka
Generate Appointment Notifications
Simulate Email/SMS Notification Workflow
Service Communication
Synchronous Communication

Appointment Service communicates with:
Patient Service
Doctor Service

using OpenFeign Clients.

Asynchronous Communication

Appointment Service publishes events to:

appointment-events

Kafka Topic.

Notification Service consumes these events and generates notifications.

Database Tables
Patients Table
patients

Fields:

id
first_name
last_name
email
phone
gender
date_of_birth
blood_group
address
emergency_contact
doctor_id
Doctors Table
doctors

Fields:

id
name
specialization
qualification
experience
consultation_fee
email
phone
Appointments Table
appointments

Fields:

id
patient_id
doctor_id
appointment_date
appointment_time
status
remarks
API Examples
Create Patient
POST /api/patients
{
  "firstName": "Rahul",
  "lastName": "Sharma",
  "email": "rahul@example.com",
  "phone": "9876543210",
  "gender": "Male",
  "dateOfBirth": "1995-01-15",
  "bloodGroup": "O+",
  "address": "Pune",
  "emergencyContact": "9876543299",
  "doctorId": 1
}
Create Doctor
POST /api/doctors
{
  "name": "Dr. Amit Sharma",
  "specialization": "Cardiologist",
  "qualification": "MBBS, MD",
  "experience": 12,
  "consultationFee": 800,
  "email": "amit@example.com",
  "phone": "9876543210"
}
Create Appointment
POST /api/appointments
{
  "patientId": 4,
  "doctorId": 1,
  "appointmentDate": "2026-07-21",
  "appointmentTime": "11:00:00",
  "status": "BOOKED",
  "remarks": "Regular Checkup"
}
Kafka Event Flow
Appointment Created
        |
        v
Appointment Service
        |
        v
Kafka Topic (appointment-events)
        |
        v
Notification Service
        |
        v
Appointment Notification Generated

Example Kafka Consumer Output:

Appointment notification received
Appointment ID: 3
Patient ID: 4
Doctor ID: 1
Status: BOOKED
Notification sent for appointment 3
Running the Application
Step 1: Start Kafka
docker compose up -d
Step 2: Start Services in Order
Eureka Discovery Server
Patient Service
Doctor Service
Appointment Service
Notification Service
API Gateway

<img width="1262" height="697" alt="Notification Service Postman" src="https://github.com/user-attachments/assets/5c8c2e7f-3878-46b0-9139-7b4cfe9fea69" />
<img width="690" height="603" alt="API Gateway" src="https://github.com/user-attachments/assets/11cee51d-181f-4c51-a542-46b5c0592871" />
<img width="1102" height="316" alt="Notification Service_Intellij Notification message by Kafka" src="https://github.com/user-attachments/assets/ece1b0f2-aa39-41df-95ca-2eeaeaf8f32d" />



Author

Vrushali Phaltane
portfolio link: https://vrushali-phaltane.vercel.app/
Java Backend Developer | Spring Boot | Microservices | Kafka | Docker | SQL | Angular
                          | Eureka Discovery   |
                          | Server :8762       |
                          +--------------------+
