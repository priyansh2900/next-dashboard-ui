#!/bin/bash
echo "Building School Management System..."

# Create output directory
mkdir -p bin

# Compile Java files
javac -cp "lib/*" -d bin src/main/java/com/school/util/*.java
javac -cp "lib/*:bin" -d bin src/main/java/com/school/model/*.java
javac -cp "lib/*:bin" -d bin src/main/java/com/school/dao/*.java
javac -cp "lib/*:bin" -d bin src/main/java/com/school/gui/*.java

if [ $? -ne 0 ]; then
    echo "Compilation failed!"
    exit 1
fi

echo "Compilation successful!"

# Run the application
echo "Starting School Management System..."
java -cp "lib/*:bin" com.school.gui.MainFrame