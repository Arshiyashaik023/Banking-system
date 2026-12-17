# 🏦 Banking Management System

A web-based Banking Management System developed using **Java, Spring Boot, MySQL, HTML, CSS, and JavaScript**. The application allows customers to securely access their accounts and perform basic banking operations through a user-friendly dashboard.

## ✨ Features

- **Customer Login:** Login using account number and PIN.
- **Account Details:** View account information and available balance.
- **Deposit Money:** Add money to an account.
- **Withdraw Money:** Withdraw money with balance validation.
- **Fund Transfer:** Transfer money between bank accounts.
- **Transaction History:** View recent deposits, withdrawals, and transfers.
- **Database Integration:** Store and retrieve banking information using MySQL.
- **Responsive Dashboard:** Clean and user-friendly banking interface.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Backend application framework |
| MySQL | Database management |
| JDBC / JdbcTemplate | Database connectivity |
| HTML | Webpage structure |
| CSS | Styling and layout |
| JavaScript | Frontend functionality |
| Maven | Project and dependency management |
| Git & GitHub | Version control |

## 📁 Project Structure

```text
Banking-system/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/arshiya/banking_web/
│       │       ├── controller/
│       │       ├── model/
│       │       ├── repository/
│       │       └── service/
│       │
│       └── resources/
│           ├── static/
│           │   └── index.html
│           ├── application.properties
│           └── application-example.properties
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## ⚙️ Setup and Installation

### Prerequisites

- Java JDK 17 or later
- MySQL Server
- Maven
- Visual Studio Code or IntelliJ IDEA

### 1. Clone the Repository

```bash
git clone https://github.com/Arshiyashaik023/Banking-system.git
```

### 2. Open the Project

```bash
cd Banking-system
```

### 3. Create the Database

Open MySQL and execute:

```sql
CREATE DATABASE banking_system;
```

Create the required tables using the database schema provided with the project.

### 4. Configure Database Credentials

Set the following environment variables in Windows CMD:

```cmd
set DB_URL=jdbc:mysql://localhost:3306/banking_system
set DB_USERNAME=root
set DB_PASSWORD=your_mysql_password
```

Use your own MySQL credentials. Never commit real passwords to GitHub.

### 5. Run the Application

```cmd
mvnw.cmd spring-boot:run
```

### 6. Open in Browser

```text
http://localhost:8080
```

## 🔮 Future Enhancements

- Separate Admin and Customer Login
- Secure PIN storage using password hashing
- Session-based authentication and authorization
- Improved transaction security
- Mini statement and downloadable account statements
- Enhanced admin dashboard

## 👩‍💻 Developer

Developed as a hands-on Java full-stack project to understand backend development, database integration, REST APIs, and frontend-backend communication.

**GitHub:** https://github.com/Arshiyashaik023

---

⭐ If you find this project interesting, feel free to explore the repository!
