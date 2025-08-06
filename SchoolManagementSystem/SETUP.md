# Quick Setup Guide

## Prerequisites
1. **Java JDK 8+** - Download from Oracle or use OpenJDK
2. **MySQL Server** - Download from MySQL official website
3. **MySQL JDBC Driver** - Download mysql-connector-java.jar

## Quick Start (5 minutes)

### Step 1: Database Setup
```bash
# Start MySQL service
sudo service mysql start  # Linux
# or
net start mysql  # Windows

# Connect to MySQL
mysql -u root -p

# Create database
CREATE DATABASE school_management;
exit;

# Import schema
mysql -u root -p school_management < sql/school_management_schema.sql
```

### Step 2: JDBC Driver
1. Download `mysql-connector-java.jar` from [MySQL Downloads](https://dev.mysql.com/downloads/connector/j/)
2. Place it in the `lib/` directory

### Step 3: Configure Database Connection
Edit `src/main/java/com/school/util/DatabaseConnection.java`:
```java
private static final String DB_PASSWORD = "your_mysql_password";
```

### Step 4: Run the Application

**Windows:**
```bash
build.bat
```

**Linux/Mac:**
```bash
./build.sh
```

## Default Login
- The application will connect directly to the database
- No user authentication required (basic version)

## Test Data Included
- 3 Teachers: John Smith, Sarah Johnson, Michael Brown
- 3 Students: Alice Wilson, Bob Davis, Charlie Miller
- 5 Classes and Subjects
- 2 Sample Notifications

## Troubleshooting
- **Connection Failed**: Check MySQL is running and password is correct
- **Compilation Error**: Ensure JDK is installed and mysql-connector-java.jar is in lib/
- **GUI Issues**: Try different screen resolution or update Java

## Next Steps
1. Test database connection using the Database menu
2. Explore the Students tab to see sample data
3. Try the Attendance tab to mark student attendance
4. Check Notifications tab for sample notifications

For detailed documentation, see [README.md](README.md)