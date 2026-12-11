# Course Registration System (JavaFX + Oracle XE)

A desktop **Course Registration System** built with **JavaFX** and **Oracle 11g Express Edition (JDBC / `ojdbc6.jar`)**.

## Features (7 Scenes)
1. **Login (`LoginView`)** — Authenticates users against the `USERS` table.
2. **Dashboard (`DashboardView`)** — Central navigation hub for all modules.
3. **Students (`StudentsView`)** — Full CRUD (`Add`, `Update`, `Delete` with confirmation) on the `STUDENTS` table.
4. **Courses (`CoursesView`)** — Full CRUD (`Add`, `Update`, `Delete` with confirmation) on the `COURSES` table using `Spinner` controls for credit hours and capacity.
5. **Register Course (`RegisterView`)** — Registers a student in a course for a selected semester (`RadioButton`) and date (`DatePicker`), preventing duplicate enrollments and over-capacity registrations.
6. **Student Registrations (`RecordsView`)** — Displays joined registration records, filters by student, and supports dropping courses.
7. **Reports / Search (`ReportsView`)** — `TabPane` with Course Statistics (Capacity, Registered, Available seats) and live Student Search.

## Oracle Database Schema (`schema.sql`)
* **Connection:** `jdbc:oracle:thin:@localhost:1521:XE` (User: `COURSES`, Password: `Aa#123456`)
* **Tables:** `USERS`, `STUDENTS`, `COURSES`, `REGISTRATIONS` (with foreign keys `ON DELETE CASCADE`)
* **Sequences:** `students_seq`, `courses_seq`, `registrations_seq`
* **Default Login:** `admin` / `1234` (or `registrar` / `1234`)

## How to Run
* **VS Code:** Press `Ctrl+F5` (**Run → Run Without Debugging**) using **Liberica JDK 25 Full** (built-in JavaFX).
* **Terminal:**
  ```powershell
  java -cp "CourseRegistration\build\classes;CourseRegistration\ojdbc6.jar" courseregistration.CourseRegistration
  ```
