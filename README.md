# Online Examination System

A simple and working console-based Online Examination System built with Core Java, OOP, JDBC, and MySQL. This project is beginner-friendly and suitable for MCA academic work, interview discussion, and GitHub presentation.

## Features

- Student registration and login
- Admin login
- Add and view exams
- Add, view, update, and delete MCQ questions
- Start exam and answer questions one by one
- Automatic score calculation
- Save results in MySQL
- View previous student results
- Input validation and exception handling

## Technologies Used

- Java
- Core OOP concepts
- JDBC
- MySQL
- Collections (`ArrayList`)
- Exception Handling

## Project Structure

```text
Student_examination/
├── config.properties
├── database.sql
├── README.md
├── .gitignore
└── src/
    ├── Main.java
    ├── DBConnection.java
    ├── User.java
    ├── Exam.java
    ├── Question.java
    ├── Result.java
    ├── UserDAO.java
    ├── ExamDAO.java
    ├── QuestionDAO.java
    ├── ResultDAO.java
    ├── AuthService.java
    ├── StudentService.java
    ├── AdminService.java
    ├── InputUtil.java
    └── ValidationUtil.java
```

## Database Setup

1. Install MySQL Server and MySQL Workbench if needed.
2. Open MySQL Workbench or MySQL command line.
3. Run the SQL file:

```sql
SOURCE path_to_your_project/database.sql;
```

4. This will create:
   - `online_exam` database
   - `users`, `exams`, `questions`, and `results` tables
   - default admin account
   - sample exams and questions

## MySQL Configuration

Update [config.properties](C:/Users/saura/Desktop/java project/Student_examination/config.properties) before running:

```properties
db.url=jdbc:mysql://localhost:3306/online_exam
db.username=your_mysql_username
db.password=your_mysql_password
```

Do not hardcode your real password in code. Only change it in `config.properties`.

## JDBC Driver Installation

1. Download `mysql-connector-j` from the official MySQL site.
2. In VS Code, create a folder named `lib` in the project root.
3. Copy the downloaded `.jar` file into the `lib` folder.
4. Add that jar to your Java project classpath in VS Code.

Example jar name:

```text
mysql-connector-j-9.x.x.jar
```

## How to Run in VS Code

1. Open this project folder in VS Code.
2. Install the `Extension Pack for Java` if you do not already have it.
3. Update `config.properties`.
4. Make sure MySQL server is running.
5. Make sure `database.sql` has been executed.
6. Add the MySQL JDBC jar to the classpath.
7. Compile the source files:

```powershell
javac -d bin src\*.java
```

8. Run the application:

```powershell
java -cp "bin;lib\mysql-connector-j-9.x.x.jar" Main
```

Replace the jar name with the actual file you downloaded.

## Default Admin Credentials

- Email: `admin@gmail.com`
- Password: `admin123`

You can change the admin password later by updating the row in the `users` table.

## Application Flow

- `Main.java` shows the main menu.
- `AuthService.java` handles registration and login.
- `AdminService.java` handles exam and question management.
- `StudentService.java` handles available exams, exam attempts, and result viewing.
- DAO classes contain JDBC queries for database operations.
- `DBConnection.java` reads database details from `config.properties`.

## Sample Screenshots

- Add screenshots here after running the project.
- Example: main menu, admin menu, start exam, results screen.

## Future Improvements

- Timer support for exams
- Password hashing
- Question categories
- Result percentage and grade
- Better reporting and search filters

## Test Cases

1. Register a new student with a unique email and verify login works.
2. Try registering with the same email and verify duplicate registration is blocked.
3. Login as admin and add a new exam.
4. Add questions to that exam and verify they appear in the question list.
5. Login as a student, start the exam, answer questions, and verify score calculation.
6. Check MySQL `results` table to confirm the result is stored.
7. Open "View My Results" and verify exam name, score, total questions, and date are shown.
