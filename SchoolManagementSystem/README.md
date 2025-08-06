# School Management System

A comprehensive Java-based desktop application for managing school operations including student information, attendance tracking, timetable management, notifications, and results management.

## Features

### 🎓 Student Management
- Add, edit, and delete student records
- Store comprehensive student information including personal details, parent information, and academic data
- Search and filter students by various criteria
- Class-wise student organization

### 📊 Attendance Tracking
- **Student Attendance**: Mark and track daily student attendance
- **Teacher Attendance**: Monitor teacher attendance records
- Attendance statistics and reports
- Class-wise attendance management
- Historical attendance data

### 📅 Timetable Management
- Create and manage class timetables
- Subject-wise scheduling
- Teacher assignment to classes
- Room allocation
- Conflict detection and resolution

### 📢 Notification System
- Create and manage school-wide notifications
- Target specific audiences (Students, Teachers, Parents, or All)
- Different notification types (General, Academic, Event, Emergency, Holiday)
- Notification expiration and status management

### 📈 Results Management
- Record and manage student exam results
- Grade calculation and assignment
- Performance tracking
- Report generation

### 📋 Additional Features
- Dashboard with quick statistics
- Database connectivity with MySQL
- User-friendly GUI with tabbed interface
- Search and filter capabilities
- Data validation and error handling

## Technology Stack

- **Programming Language**: Java 8+
- **GUI Framework**: Java Swing
- **Database**: MySQL 5.7+
- **Database Connectivity**: JDBC
- **Architecture**: MVC Pattern with DAO Layer

## Project Structure

```
SchoolManagementSystem/
├── src/main/java/com/school/
│   ├── model/          # Entity classes
│   │   ├── Student.java
│   │   ├── Teacher.java
│   │   ├── Attendance.java
│   │   ├── Timetable.java
│   │   ├── Notification.java
│   │   └── Result.java
│   ├── dao/            # Data Access Objects
│   │   ├── StudentDAO.java
│   │   ├── AttendanceDAO.java
│   │   ├── TimetableDAO.java
│   │   └── NotificationDAO.java
│   ├── util/           # Utility classes
│   │   └── DatabaseConnection.java
│   └── gui/            # GUI classes
│       └── MainFrame.java
├── sql/                # Database schema
│   └── school_management_schema.sql
├── lib/                # External libraries (JDBC driver)
├── bin/                # Compiled classes
├── build.bat           # Windows build script
├── build.sh            # Linux/Mac build script
└── README.md           # This file
```

## Prerequisites

1. **Java Development Kit (JDK) 8 or higher**
2. **MySQL Server 5.7 or higher**
3. **MySQL JDBC Driver** (mysql-connector-java.jar)

## Installation & Setup

### 1. Database Setup

1. Install MySQL Server on your system
2. Create a new database:
   ```sql
   CREATE DATABASE school_management;
   ```
3. Import the database schema:
   ```bash
   mysql -u root -p school_management < sql/school_management_schema.sql
   ```

### 2. JDBC Driver Setup

1. Download MySQL JDBC Driver (mysql-connector-java.jar) from the official MySQL website
2. Place the JAR file in the `lib/` directory

### 3. Database Configuration

1. Open `src/main/java/com/school/util/DatabaseConnection.java`
2. Update the database connection parameters:
   ```java
   private static final String DB_URL = "jdbc:mysql://localhost:3306/school_management";
   private static final String DB_USERNAME = "your_username";
   private static final String DB_PASSWORD = "your_password";
   ```

### 4. Compilation and Execution

#### Windows:
```bash
build.bat
```

#### Linux/Mac:
```bash
chmod +x build.sh
./build.sh
```

#### Manual Compilation:
```bash
# Create bin directory
mkdir bin

# Compile (Windows)
javac -cp "lib/*" -d bin src/main/java/com/school/util/*.java
javac -cp "lib/*;bin" -d bin src/main/java/com/school/model/*.java
javac -cp "lib/*;bin" -d bin src/main/java/com/school/dao/*.java
javac -cp "lib/*;bin" -d bin src/main/java/com/school/gui/*.java

# Run (Windows)
java -cp "lib/*;bin" com.school.gui.MainFrame

# For Linux/Mac, replace semicolons (;) with colons (:)
```

## Usage Guide

### 1. Starting the Application
- Run the application using the build scripts or manual compilation
- The main window will open with a tabbed interface

### 2. Database Connection
- Use the "Database" menu to test your database connection
- Ensure your MySQL server is running and credentials are correct

### 3. Student Management
- Navigate to the "Students" tab
- Use "Add Student" to register new students
- Search for students using the search functionality
- Edit or delete student records as needed

### 4. Attendance Management
- Go to the "Student Attendance" tab
- Select a class and date
- Mark attendance for each student
- Save the attendance records

### 5. Timetable Management
- Use the "Timetable" tab to manage class schedules
- Add, edit, or delete timetable entries
- View timetables by class

### 6. Notifications
- Create and manage school notifications in the "Notifications" tab
- Set target audiences and expiration dates
- View active notifications on the dashboard

### 7. Results Management
- Record and view student results in the "Results" tab
- Generate reports and track performance

## Database Schema

The system uses the following main tables:

- **students**: Student information and personal details
- **teachers**: Teacher information and qualifications
- **classes**: Class definitions and academic years
- **subjects**: Subject information
- **student_attendance**: Daily student attendance records
- **teacher_attendance**: Teacher attendance records
- **timetable**: Class scheduling information
- **notifications**: School notification system
- **exams**: Exam definitions
- **results**: Student exam results

## Sample Data

The database schema includes sample data for:
- 3 sample teachers
- 3 sample students
- 5 classes
- 5 subjects
- 2 sample notifications

## Troubleshooting

### Common Issues:

1. **Database Connection Failed**
   - Check MySQL server is running
   - Verify database credentials in DatabaseConnection.java
   - Ensure MySQL JDBC driver is in the lib/ directory

2. **Compilation Errors**
   - Verify JDK is installed and JAVA_HOME is set
   - Check all required JAR files are in the lib/ directory
   - Ensure proper file permissions

3. **ClassNotFoundException**
   - Make sure MySQL JDBC driver is in the classpath
   - Verify the JAR file is not corrupted

4. **GUI Display Issues**
   - Try different Look and Feel settings
   - Check screen resolution and scaling settings

## Development

### Adding New Features
1. Create model classes in the `model` package
2. Implement DAO classes for database operations
3. Add GUI components in the `gui` package
4. Update database schema if needed

### Code Structure
- Follow MVC architecture pattern
- Use DAO pattern for database operations
- Implement proper error handling
- Add input validation for user inputs

## Contributing

1. Fork the repository
2. Create a feature branch
3. Implement your changes
4. Add proper documentation
5. Test thoroughly
6. Submit a pull request

## License

This project is developed for educational purposes. Feel free to modify and distribute as needed.

## Support

For questions or issues:
1. Check the troubleshooting section
2. Review the database schema and sample data
3. Verify all prerequisites are properly installed
4. Test database connectivity using the built-in test feature

## Future Enhancements

Potential improvements that could be added:
- User authentication and role-based access
- Fee management system
- Library management integration
- Transport management
- Event management
- Mobile app integration
- Email notifications
- Advanced reporting features
- Data export capabilities
- Backup and restore functionality

---

**Note**: This is a desktop application designed for single-user or local network use. For multi-user environments, consider implementing proper user authentication and concurrent access controls.