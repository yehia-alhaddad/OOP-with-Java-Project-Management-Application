# Academic Project Management System (Java Swing)

An Object-Oriented Java desktop application built with `javax.swing` for managing university capstone projects, supervisor allocations, presentation scheduling, and report evaluations across four user roles.

## Role-Based Modules (`src/main/java/`)
- **Admin:** Account provisioning and management (`Admin.java`, `Admin_User.java`, `EditLecturer.java`, `EditStudent.java`, `AssignProjectManager.java`).
- **Project Manager:** Student allotment, supervisor assignment, and presentation scheduling (`AllotStudentsGUI.java`, `AssignSupervisorGUI.java`, `ConfirmDateOfPresentation.java`, `CreateProjectForm.java`, `EditProjectManager.java`).
- **Lecturer / Supervisor:** Submission review and structured report evaluation with feedback (`Lecturer.java`, `LecturerMainMenu.java`, `EvaluateReportWithFeedback.java`, `LecturerProfile.java`).
- **Student:** Project status dashboard and profile management (`Dashboard.java`).

## Repository Structure
``text
├── src/main/java/         # Java Swing GUI forms and OOP domain classes
├── *.txt                  # File-backed persistence for users, feedback, and presentations
└── README.md
``

## Tech Stack
- Java, `javax.swing`, NetBeans GUI Builder, File-based persistence