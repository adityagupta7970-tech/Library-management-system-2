# Library Management System

![Library Management System Banner](lms_dashboard_preview_1773584907805.png)

A comprehensive, production-ready Library Management System built with Java and Spring Boot. This application provides a robust platform for managing books, tracking issues, and handling returns with an intuitive web interface.

## 🚀 Features

- **Dashboard**: Get a quick overview of library statistics, including total books and active issues.
- **Book Management**:
  - Browse the complete library catalog.
  - Add new books with details like Title, Author, and ISBN.
  - Real-time availability tracking.
- **Issue Tracking**:
  - Issue books to members efficiently.
  - Automatic validation of book availability.
  - View all active issues with borrower details and due dates.
- **Return System**:
  - Simple one-click return process.
  - Automatically updates book availability upon return.

## 🛠️ Tech Stack

- **Backend**: Java 17, Spring Boot 3.2.4
- **Persistence**: Spring Data JPA, Hibernate, H2 In-Memory Database
- **Frontend**: Thymeleaf, HTML5, CSS3
- **Build Tool**: Maven

## 📋 Prerequisites

- **Java Development Kit (JDK) 17** or higher.
- **Maven** 3.6 or higher.
- A modern web browser.

## ⚙️ Installation & Setup

1. **Clone the repository**:
   ```bash
   git clone https://github.com/your-username/Library-Management-System.git
   cd Library-Management-System
   ```

2. **Configure Database**:
   The app uses an H2 in-memory database by default. Configuration can be found in `src/main/resources/application.properties`.

3. **Build the project**:
   ```bash
   mvn clean install
   ```

## 🏃 How to Run

1. **Start the application**:
   ```bash
   mvn spring-boot:run
   ```

2. **Access the App**:
   Open your browser and navigate to: [http://localhost:8080](http://localhost:8080)

3. **Database Console** (Optional):
   Access the H2 Console at [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
   - JDBC URL: `jdbc:h2:mem:library_db`
   - User Name: `sa`
   - Password: (leave empty)

## 📂 Project Structure

```text
src/main/java/com/library/lms/
├── controller   # Spring MVC Controllers (Web Endpoints)
├── model        # JPA Entities (Book, Issue)
├── repository   # Spring Data JPA Repositories
├── service      # Business Logic Layer
└── LibraryManagementSystemApplication.java # Main Application Class

src/main/resources/
├── templates    # Thymeleaf HTML Templates
└── application.properties # Configuration
```

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.
