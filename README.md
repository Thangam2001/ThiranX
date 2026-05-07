# ThiranX - Work Management Application

ThiranX is a robust console-based Work Management System designed to streamline task assignment, progress tracking, and team collaboration. Built with a clean MVC architecture, it provides a secure and efficient way for managers and employees to coordinate their daily operations.

## 🚀 Features

### **Manager Dashboard**
*   **Employee Management**: Register new team members and remove existing ones.
*   **Task Assignment**: Create tasks with detailed descriptions, priority levels, and due dates.
*   **Real-time Tracking**: Monitor the status of all tasks assigned to subordinates.
*   **Analytics**: Generate summary reports to visualize team productivity and task completion rates.

### **Employee Dashboard**
*   **Task Overview**: View personal task lists and deep-dive into detailed task reports.
*   **Status Updates**: Efficiently transition tasks between `PENDING`, `IN_PROGRESS`, `COMPLETED`, and `CANCELLED`.
*   **Collaborative Reassignment**: Reassign tasks to colleagues within the same team when necessary.
*   **Notifications**: Stay updated with an internal notification system for new task assignments.

### **Security & Persistence**
*   **BCrypt Hashing**: All user passwords are encrypted using industry-standard BCrypt.
*   **MySQL Persistence**: Reliable data storage for all employees, tasks, and notifications.
*   **Secure Config**: Externalized database configuration using `.env` files.

## 🛠️ Tech Stack

*   **Language**: Java (JDK 17+)
*   **Architecture**: Model-View-Controller (MVC)
*   **Database**: MySQL 8.0+
*   **Authentication**: jBCrypt
*   **Dependency**: MySQL Connector/J

## 📂 Project Structure

```text
ThiranX/
├── src/
│   ├── controller/      # Application flow logic
│   ├── service/         # Business rules and validation
│   ├── repository/      # Database CRUD operations (JDBC)
│   ├── model/           # Data entities and Enums
│   ├── view/            # CLI interaction layers
│   ├── db/              # Database connection and initialization
│   ├── util/            # Helpers (.env config, Password hashing)
│   └── ThiranX.java     # Application Entry Point
└── README.md
```

## ⚙️ Setup Instructions

### 1. Database Configuration
Create a MySQL database named `thiranx` and configure your credentials in `src/util/.env`:
```env
DB_URL=jdbc:mysql://localhost:3306/thiranx
DB_USER=your_username
DB_PASSWORD=your_password
```

### 2. Dependencies
Ensure the following JARs are in your classpath:
*   `mysql-connector-j-x.x.x.jar`
*   `jbcrypt-x.x.x.jar`

### 3. Running the Application
Compile and run the `ThiranX.java` file. On the first launch, the system will automatically create a default administrator account if the database is empty:
*   **Email**: `admin@thiranx.com`
*   **Password**: `Admin@123`

## 📝 License
This project is for educational purposes. Feel free to use and modify it for your own learning!
