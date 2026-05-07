# ThiranX - Technical Documentation

## 1. Introduction
ThiranX is a console-based Work Management System designed for small to medium-sized teams. It facilitates a hierarchical structure where Managers can assign and track tasks, and Employees can manage their workload and collaborate with peers.

## 2. Architecture (MVC)
The project follows a strict **Model-View-Controller** pattern to ensure separation of concerns:

-   **Model**: Contains the data structures (`Employee`, `Task`, `Notification`) and Enums (`Role`, `Priority`, `TaskStatus`).
-   **View**: Handles CLI input and output. It is purely presentational and does not contain business logic.
-   **Controller**: Orchestrates the flow. It captures user input from the View, calls the appropriate Service, and updates the View based on the results.
-   **Service**: The "Brain" of the application. Contains all business logic, validation rules, and permission checks.
-   **Repository**: The Data Access Layer (DAL). It executes SQL queries and maps ResultSet objects to Models.

---

## 3. Data Model & Database Schema

### 3.1 Employees Table
| Column | Type | Description |
| :--- | :--- | :--- |
| `employeeID` | INT (PK) | Auto-incremented unique ID |
| `name` | VARCHAR | Full name of the employee |
| `email` | VARCHAR (Unique)| Login credential |
| `password` | VARCHAR | BCrypt hashed password |
| `dob` | DATE | Date of birth |
| `mobileNo` | VARCHAR | Contact number |
| `role` | ENUM | `MANAGER` or `EMPLOYEE` |
| `reportingTo`| INT | Foreign Key to `employeeID` (Self-referencing) |

### 3.2 Tasks Table
| Column | Type | Description |
| :--- | :--- | :--- |
| `taskID` | INT (PK) | Auto-incremented unique ID |
| `taskName` | VARCHAR | Title of the task |
| `description`| TEXT | Detailed requirements |
| `assignedBy` | INT | FK to `employees.employeeID` (Manager) |
| `assignedTo` | INT | FK to `employees.employeeID` (Employee) |
| `priority` | ENUM | `LOW`, `MEDIUM`, `HIGH` |
| `dueDate` | BIGINT | Unix timestamp for deadline |
| `status` | ENUM | `PENDING`, `IN_PROGRESS`, `COMPLETED`, `CANCELLED` |

---

## 4. Key Workflows

### 4.1 Authentication Workflow
1. User enters Email and Password in `LoginView`.
2. `LoginController` passes credentials to `LoginService`.
3. `LoginService` fetches the hashed password from `LoginRepository`.
4. `PasswordUtil` verifies the hash.
5. If valid, the `Employee` object is returned to `AppController` to establish a session.

### 4.2 Task Assignment Workflow
1. Manager selects "Task Assign" in `ManagerDashboard`.
2. Manager selects an employee from their list.
3. `ManagerService` validates the task details (e.g., due date not in the past).
4. `ManagerRepository` inserts the task and a corresponding record in the `notifications` table.

### 4.3 Task Reassignment (Peer-to-Peer)
1. Employee selects "Reassign a task".
2. System fetches colleagues (others reporting to the same manager).
3. `EmployeeService` updates the `assignedTo` field in the database.
4. A notification is sent to the new owner.

---

## 5. Security Implementation
- **Password Hashing**: The system never stores plain-text passwords. It uses `BCrypt.hashpw()` with a salt.
- **Environment Variables**: Database credentials are kept in `src/util/.env` and excluded from source control via `.gitignore`.
- **Validation**: All user inputs are validated in the Service layer before reaching the Repository.

---

## 6. Setup & Maintenance
### Configuration
The `Config.java` utility reads the `.env` file. Ensure the path is correct relative to your execution environment.

### Adding New Features
To add a new feature (e.g., "Comments on Tasks"):
1. Update the `Task` model.
2. Update the Database schema.
3. Add a method in `TaskRepository` for CRUD.
4. Implement business logic in `TaskService`.
5. Update `TaskView` and `ManagerController`/`EmployeeController`.
