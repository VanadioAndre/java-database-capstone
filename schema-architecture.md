# Smart Clinic Management System – Architecture Design

## Section 1: Architecture Summary

The Smart Clinic Management System is a Spring Boot application built on a three-tier architecture. The Presentation tier contains server-rendered Thymeleaf pages for the Admin and Doctor dashboards, plus REST API consumers such as the Appointments, PatientDashboard and PatientRecord modules (and future mobile or third-party clients) that exchange JSON over HTTP. The Application tier is the Spring Boot backend. It combines Spring MVC controllers that return HTML views with REST controllers that return JSON, and both kinds of controller send every request through one shared service layer. That service layer holds the business rules, for example checking a doctor's availability before booking an appointment.

The Data tier uses two databases. MySQL, accessed through Spring Data JPA repositories, stores structured relational data (patients, doctors, appointments and admins) as JPA entities annotated with `@Entity`. MongoDB, accessed through Spring Data MongoDB repositories, stores flexible document-based data such as prescriptions, mapped to classes annotated with `@Document`. Because each layer is kept separate, the layers can be developed, tested and scaled on their own. The application can also be packaged as a Docker container and deployed through CI/CD pipelines.

## Section 2: Numbered Flow of Data and Control

1. **User Interface:** A user opens a Thymeleaf dashboard (AdminDashboard or DoctorDashboard), or a REST client (Appointments, PatientDashboard, PatientRecord, mobile app) sends an HTTP request to the API.
2. **Controller Layer:** Based on the URL path and HTTP method, the request is routed either to a Thymeleaf controller (for HTML views) or to a REST controller (for JSON responses). The controller validates the input and coordinates the rest of the request/response flow.
3. **Service Layer:** The controller hands the work to the service layer, which applies business rules and validations and coordinates workflows that involve several entities, such as checking doctor availability before scheduling an appointment.
4. **Repository Layer:** The service calls the matching repository: Spring Data JPA repositories for MySQL data (Patient, Doctor, Appointment, Admin) or a Spring Data MongoDB repository for prescriptions.
5. **Database Access:** The repositories read from or write to the underlying databases. MySQL holds the normalized relational schema with constraints, and MongoDB holds flexible, nested prescription documents.
6. **Model Binding:** The data that comes back is mapped into Java model classes. MySQL rows become JPA entities (`@Entity`) and MongoDB documents become document objects (`@Document`), so the application works with the same kind of objects whichever database the data came from.
7. **Response:** The models return to the controller. In MVC flows they are passed to Thymeleaf templates and rendered as dynamic HTML for the browser. In REST flows the models, or DTOs built from them, are serialized to JSON and returned in the HTTP response. This completes the request/response cycle.
