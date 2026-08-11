CREATE DATABASE IF NOT EXISTS online_exam;
USE online_exam;

CREATE TABLE IF NOT EXISTS users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role VARCHAR(20) NOT NULL
);

CREATE TABLE IF NOT EXISTS exams (
    exam_id INT PRIMARY KEY AUTO_INCREMENT,
    exam_name VARCHAR(100) NOT NULL,
    duration INT NOT NULL
);

CREATE TABLE IF NOT EXISTS questions (
    question_id INT PRIMARY KEY AUTO_INCREMENT,
    exam_id INT NOT NULL,
    question_text VARCHAR(500) NOT NULL,
    option_a VARCHAR(255) NOT NULL,
    option_b VARCHAR(255) NOT NULL,
    option_c VARCHAR(255) NOT NULL,
    option_d VARCHAR(255) NOT NULL,
    correct_answer VARCHAR(1) NOT NULL,
    CONSTRAINT fk_questions_exam FOREIGN KEY (exam_id) REFERENCES exams(exam_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS results (
    result_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    exam_id INT NOT NULL,
    score INT NOT NULL,
    total_questions INT NOT NULL,
    exam_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_results_user FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    CONSTRAINT fk_results_exam FOREIGN KEY (exam_id) REFERENCES exams(exam_id) ON DELETE CASCADE
);

INSERT INTO users (name, email, password, role)
VALUES ('Admin', 'admin@gmail.com', 'admin123', 'ADMIN')
ON DUPLICATE KEY UPDATE
name = VALUES(name),
password = VALUES(password),
role = VALUES(role);

INSERT INTO exams (exam_id, exam_name, duration) VALUES
(1, 'Java Basics Test', 30),
(2, 'Database Fundamentals', 25)
ON DUPLICATE KEY UPDATE
exam_name = VALUES(exam_name),
duration = VALUES(duration);

INSERT INTO questions (question_id, exam_id, question_text, option_a, option_b, option_c, option_d, correct_answer) VALUES
(1, 1, 'What does OOP stand for?', 'Object Oriented Programming', 'Online Operating Program', 'Object Operating Process', 'None of these', 'A'),
(2, 1, 'Which keyword is used to inherit a class in Java?', 'implement', 'inherits', 'extends', 'super', 'C'),
(3, 1, 'Which collection stores multiple values dynamically?', 'ArrayList', 'int', 'Scanner', 'System', 'A'),
(4, 2, 'What does SQL stand for?', 'Structured Query Language', 'Simple Query Logic', 'Sequential Question Language', 'System Query Link', 'A'),
(5, 2, 'Which JDBC object is used for parameterized queries?', 'Statement', 'PreparedStatement', 'ConnectionPool', 'DriverManager', 'B'),
(6, 2, 'Which clause is used to combine rows from multiple tables?', 'ORDER BY', 'GROUP BY', 'JOIN', 'LIMIT', 'C')
ON DUPLICATE KEY UPDATE
exam_id = VALUES(exam_id),
question_text = VALUES(question_text),
option_a = VALUES(option_a),
option_b = VALUES(option_b),
option_c = VALUES(option_c),
option_d = VALUES(option_d),
correct_answer = VALUES(correct_answer);
