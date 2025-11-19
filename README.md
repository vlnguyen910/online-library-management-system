# 📚 Online Library Management System

A web-based library management system built with Java EE, allowing users to browse books, manage borrowing records, and administrators to manage the library inventory.

## 🎯 Features

### For Users

- **User Authentication**: Secure login and registration with password hashing
- **Browse Books**: View available books with filtering by category
- **Book Search**: Search books by title, author, or category
- **Borrow Management**: Request and manage book borrowing
- **Borrow History**: View borrowing and return records
- **User Profile**: Update personal information and password
- **Wishlist**: Save favorite books

### For Administrators

- **Book Management**: Add, edit, and delete books
- **Inventory Tracking**: Monitor book availability and inventory records
- **User Management**: Manage user accounts and statuses
- **Statistics**: View monthly borrowing statistics
- **Fine Management**: Track and manage overdue fines

## 🛠 Tech Stack

| Component | Technology |
|-----------|-----------|
| **Backend** | Java EE (Jakarta Servlet/JSP) |
| **Frontend** | JSP, HTML5, CSS3, JavaScript |
| **Database** | Microsoft SQL Server |
| **Build Tool** | Apache Ant |
| **Libraries** | Jakarta JSTL, SQL JDBC Driver |

## 📋 Prerequisites

- **Java Development Kit (JDK)** 11 or higher
- **Apache Ant** 1.6.5 or higher
- **Apache Tomcat** 10.0+ or similar Java EE server
- **Microsoft SQL Server** 2019 or higher
- **SQL Server JDBC Driver** (included in lib/)

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/yourusername/online-library.git
cd online-library
```

### 2. Configure Database Connection

Edit [`src/java/utils/DBUtil.java`](src/java/utils/DBUtil.java) and update the database credentials:

```java
private static final String DB_NAME = "library_system";
private static final String DB_USER_NAME = "SA";
private static final String DB_PASSWORD = "your_password";
```

### 3. Initialize Database

Run the migration script to create the database schema:

```bash
sqlcmd -S localhost -U SA -P your_password -i src/java/migrations/givenDBedited.sql
```

Or use SQL Server Management Studio to execute [`src/java/migrations/givenDBedited.sql`](src/java/migrations/givenDBedited.sql).

### 4. Build the Project

```bash
ant
```

This compiles the source code and creates a WAR file in the `dist/` directory.

### 5. Deploy to Application Server

#### For Apache Tomcat

```bash
cp dist/online-library.war $TOMCAT_HOME/webapps/
# Restart Tomcat
```

#### For Other Servers

Use your server's management console to deploy the WAR file.

### 6. Access the Application

Open your web browser and navigate to:

```
http://localhost:8080/online-library/
```

**Note:** Port and context path may vary based on your server configuration. Check [`web/META-INF/context.xml`](web/META-INF/context.xml) for the context path.

## 📁 Project Structure

```
online-library/
├── src/
│   ├── conf/                 # Configuration files
│   ├── java/
│   │   ├── controllers/      # Servlet controllers
│   │   ├── dao/              # Data Access Objects
│   │   ├── dto/              # Data Transfer Objects
│   │   ├── utils/            # Utility classes (DB, Password)
│   │   └── migrations/       # SQL migration scripts
├── web/                      # JSP pages and web resources
│   ├── admin/               # Admin-specific pages
│   ├── hinh/                # Book cover images
│   ├── META-INF/            # Web application metadata
│   └── WEB-INF/             # Web application configuration
├── lib/                     # External libraries
├── nbproject/               # NetBeans project configuration
├── build.xml                # Ant build configuration
└── README.md               # This file
```

## 🗄️ Database Schema

### Core Tables

- **users** - User account information with role-based access
- **books** - Book catalog with availability tracking
- **borrow_records** - Borrowing transactions and due dates
- **book_requests** - Book request/reservation system
- **fines** - Overdue fine tracking
- **inventory_record** - Book quantity adjustment history
- **system_config** - Application configuration

## 👥 Default User Credentials

### Admin Account

- **Email**: `alice.admin@example.com`
- **Password**: Check [`src/java/migrations/givenDBedited.sql`](src/java/migrations/givenDBedited.sql) for initial setup

### Regular User Account

- **Email**: `No@example.com`
- **Password**: Check migration script

**⚠️ Change these credentials immediately in production!**

## 🔐 Security Features

- **Password Hashing**: SHA-256 with salt
- **Session Management**: Secure session-based authentication
- **SQL Injection Prevention**: Prepared statements
- **Input Validation**: Client and server-side validation

## 📊 Database Configuration

Database settings are defined in [`src/java/utils/DBUtil.java`](src/java/utils/DBUtil.java):

```java
private static final String DB_NAME = "library_system";
private static final String DB_USER_NAME = "SA";
private static final String DB_PASSWORD = "12345";
```

Fine and borrowing settings are in [`src/java/migrations/givenDBedited.sql`](src/java/migrations/givenDBedited.sql):

- Default borrowing duration: 14 days
- Overdue fine: $0.50 per day

## 🎨 Key Features Implementation

### User Authentication

- Implemented in [`src/java/controllers/MainController.java`](src/java/controllers/MainController.java)
- Password hashing using [`src/java/utils/PasswordUtil.java`](src/java/utils/PasswordUtil.java)

### Book Management

- DAO: [`src/java/dao/BookDAO.java`](src/java/dao/BookDAO.java)
- Model: [`src/java/dto/Book.java`](src/java/dto/Book.java)

### Borrowing System

- DAO: [`src/java/dao/BorrowDAO.java`](src/java/dao/BorrowDAO.java)
- Records tracked in borrow_records table

### Admin Features

- DAO: [`src/java/dao/AdminDAO.java`](src/java/dao/AdminDAO.java)
- Statistics: [`src/java/dao/StatisticDAO.java`](src/java/dao/StatisticDAO.java)

## 🐛 Build & Deployment Targets

### Available Ant Targets

```bash
# Clean and build
ant clean build

# Build only
ant build

# Deploy to server
ant run-deploy

# Debug mode
ant debug

# Create distribution
ant dist
```

Check [`build.xml`](build.xml) and [`nbproject/build-impl.xml`](nbproject/build-impl.xml) for all available targets.

## 🔧 Configuration Files

| File | Purpose |
|------|---------|
| [`nbproject/project.properties`](nbproject/project.properties) | Project build settings |
| [`nbproject/build-impl.xml`](nbproject/build-impl.xml) | Ant build implementation |
| [`web/WEB-INF/web.xml`](web/WEB-INF/web.xml) | Web application deployment descriptor |
| [`web/META-INF/context.xml`](web/META-INF/context.xml) | Tomcat context configuration |

## 📝 Code Conventions

- **Package Structure**: `controllers`, `dao`, `dto`, `utils`
- **Naming**:
  - Classes: PascalCase (e.g., `BookDAO`)
  - Methods: camelCase (e.g., `getBookById`)
  - Constants: UPPER_SNAKE_CASE
- **Comments**: Javadoc for public methods

## 🤝 Git Workflow

This project follows a standard Git branching model:

- **main** - Production-ready code
- **dev** - Development branch
- **feature/*** - Feature branches
- **bugfix/*** - Bug fix branches

See commit history for detailed workflow examples.

## 🐛 Troubleshooting

### Database Connection Issues

```
Error: The Java EE server classpath is not correctly set up
```

**Solution**: Set `j2ee.server.home` in project properties or run:

```bash
ant -Dj2ee.server.home=/path/to/tomcat
```

### SQL Server Connection Failed

```
Error: Cannot create connection
```

**Solution**:

1. Verify SQL Server is running
2. Check credentials in [`src/java/utils/DBUtil.java`](src/java/utils/DBUtil.java)
3. Ensure JDBC driver is in `lib/` directory

### Build Failures

```
Error: Must set build.dir
```

**Solution**: Ensure you're running `ant` from the project root directory.

## 📚 API Documentation

### Main Controller Routes

| Action | Method | Purpose |
|--------|--------|---------|
| `login` | POST | User authentication |
| `register` | POST | New user registration |
| `logout` | GET | User logout |
| `ViewNewBook` | GET | Display available books |
| `SearchBook` | GET | Search books |
| `ViewBookDetail` | GET | Show book details |

## 📄 License

This project is part of an academic course. All rights reserved.

## 👨‍💻 Authors & Contributors

### Core Team

| Name | Role | Responsibilities |
|------|------|------------------|
| **Vo Lam Nguyen** | Lead Developer | Project architecture, core backend, database design |
| **Le Nhut Anh** | Developer | Frontend development, UI/UX, JSP pages |
| **Nguyen Quoc Hoang Phap** | Developer | Database optimization, DAO layer, testing |

## 🙏 Acknowledgments

- Built with Apache Ant and NetBeans IDE
- Uses Jakarta EE (formerly Java EE) technologies
- SQL Server for robust data persistence
- Special thanks to all team members for their contributions

---

**Last Updated**: 2025
**Status**: Active Development

For issues or questions, please open an issue on GitHub or contact the development team.
