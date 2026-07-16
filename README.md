Hospital Management System

A Microservices-based Hospital Management System built using Java 21, Spring Boot, Spring Cloud, MySQL, Apache Kafka, Docker, and Eureka Service Discovery.

The application demonstrates a modern distributed architecture with independent services communicating through REST APIs using OpenFeign and event-driven communication using Apache Kafka
                        +-------------------+
                        |   API Gateway     |
                        |      :8080        |
                        +---------+---------+
                                  |
          ------------------------------------------------
          |                     |                        |
          |                     |                        |
          v                     v                        v
+----------------+    +----------------+    +----------------------+
| Patient Service|    | Doctor Service |    | Appointment Service  |
|     :8081      |    |     :8082      |    |        :8083         |
+----------------+    +----------------+    +----------+-----------+
                                                         |
                                                         |
                                                         v
                                                +------------------+
                                                | Apache Kafka     |
                                                | Topic:           |
                                                | appointment-events|
                                                +--------+---------+
                                                         |
                                                         v
                                                +------------------+
                                                | Notification     |
                                                | Service :8084    |
                                                +------------------+

                          +--------------------+
                          Technology Stack
Backend: Java 21,Spring Boot 4.1,Spring Data JPA,Hibernate ORM,Spring Validation
Microservices & Cloud: Spring Cloud,Eureka Discovery Server,Spring Cloud Gateway,OpenFeign,Spring Cloud LoadBalancer
Messaging:Apache Kafka,Event-Driven Architecture
Database:MySQL 8
DevOps & Tools:Docker,Maven,Postman,Git,GitHub
Microservices : API Gateway	8080 ,Patient Service	8081 ,Doctor Service	8082 ,Appointment Service	8083 ,Notification Service	8084
Eureka Server	8762 ,Kafka	9092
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
Future Enhancements
JWT Authentication and Authorization
Role-Based Access Control
Spring Security Integration
Email Notifications
SMS Notifications
Docker Compose for complete infrastructure
Kubernetes Deployment
Centralized Configuration Server
Distributed Tracing using Zipkin
Resilience4j Circuit Breaker
Monitoring using Prometheus and Grafana
Project Highlights
Microservices Architecture
API Gateway Pattern
Service Discovery Pattern
Event-Driven Architecture
RESTful APIs
DTO Pattern
Global Exception Handling
OpenFeign Integration
Kafka Messaging
Docker Integration
Author

Vrushali Phaltane

Java Backend Developer | Spring Boot | Microservices | Kafka | Docker | SQL | Angular
                          | Eureka Discovery   |
                          | Server :8762       |
                          +--------------------+
