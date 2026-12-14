# Academic Project Management System (Java Swing)

An Object-Oriented Java desktop application built with `javax.swing` for managing university capstone/academic projects, supervisor allocations, presentation scheduling, and report evaluations.

## Key Modules & Roles
- **Admin:** User registration and management (`Admin.java`, `EditLecturer.java`, `EditStudent.java`, `AssignProjectManager.java`)
- **Project Manager:** Allocating students, assigning supervisors, and confirming presentation dates (`AllotStudentsGUI.java`, `AssignSupervisorGUI.java`, `ConfirmDateOfPresentation.java`, `CreateProjectForm.java`)
- **Lecturer / Supervisor:** Reviewing submissions and evaluating reports with feedback (`Lecturer.java`, `LecturerMainMenu.java`, `EvaluateReportWithFeedback.java`)
- **Student:** Project dashboard and profile management (`Dashboard.java`)

## Repository Structure
``text
├── src/main/java/         # Java Swing GUI forms and OOP domain classes
├── *.txt                  # File-backed user, feedback, and presentation records
└── README.md
``

## Tech Stack
- Java (`javax.swing`), NetBeans GUI Builder, File-based persistence

## Team
Developed collaboratively by Group 42.
