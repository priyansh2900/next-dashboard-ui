@echo off
echo Building School Management System...

REM Create output directory
if not exist "bin" mkdir bin

REM Compile Java files
javac -cp "lib/*" -d bin src/main/java/com/school/util/*.java
javac -cp "lib/*;bin" -d bin src/main/java/com/school/model/*.java
javac -cp "lib/*;bin" -d bin src/main/java/com/school/dao/*.java
javac -cp "lib/*;bin" -d bin src/main/java/com/school/gui/*.java

if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!

REM Run the application
echo Starting School Management System...
java -cp "lib/*;bin" com.school.gui.MainFrame

pause