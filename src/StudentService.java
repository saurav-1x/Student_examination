import java.util.List;
import java.util.Scanner;

public class StudentService {
    private final ExamDAO examDAO;
    private final QuestionDAO questionDAO;
    private final ResultDAO resultDAO;

    public StudentService() {
        this.examDAO = new ExamDAO();
        this.questionDAO = new QuestionDAO();
        this.resultDAO = new ResultDAO();
    }

    public void showStudentMenu(Scanner scanner, User student) {
        int choice;

        do {
            System.out.println("\n========== Student Menu ==========");
            System.out.println("1. View Available Exams");
            System.out.println("2. Start Exam");
            System.out.println("3. View My Results");
            System.out.println("4. Logout");

            choice = InputUtil.readInt(scanner, "Enter your choice: ");

            switch (choice) {
                case 1:
                    viewAvailableExams();
                    break;
                case 2:
                    startExam(scanner, student);
                    break;
                case 3:
                    viewMyResults(student);
                    break;
                case 4:
                    System.out.println("Student logged out successfully.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);
    }

    private void viewAvailableExams() {
        System.out.println("\n========== Available Exams ==========");
        List<Exam> exams = examDAO.getAllExams();

        if (exams.isEmpty()) {
            System.out.println("No exams available.");
            return;
        }

        for (Exam exam : exams) {
            System.out.println("ID: " + exam.getExamId() + " | Name: " + exam.getExamName()
                    + " | Duration: " + exam.getDuration() + " minutes");
        }
    }

    private void startExam(Scanner scanner, User student) {
        System.out.println("\n========== Start Exam ==========");
        viewAvailableExams();

        int examId = InputUtil.readInt(scanner, "Enter exam ID to start: ");
        Exam exam = examDAO.getExamById(examId);

        if (exam == null) {
            System.out.println("Exam not found.");
            return;
        }

        List<Question> questions = questionDAO.getQuestionsByExamId(examId);
        if (questions.isEmpty()) {
            System.out.println("No questions available for this exam.");
            return;
        }

        int score = 0;
        int questionNumber = 1;

        System.out.println("\nStarting exam: " + exam.getExamName());
        System.out.println("Total Questions: " + questions.size());
        System.out.println("Duration: " + exam.getDuration() + " minutes");

        for (Question question : questions) {
            System.out.println("\nQuestion " + questionNumber + ": " + question.getQuestionText());
            System.out.println("A. " + question.getOptionA());
            System.out.println("B. " + question.getOptionB());
            System.out.println("C. " + question.getOptionC());
            System.out.println("D. " + question.getOptionD());

            String answer = InputUtil.readAnswerOption(scanner, "Enter your answer (A/B/C/D): ");
            if (answer.equalsIgnoreCase(question.getCorrectAnswer())) {
                score++;
            }
            questionNumber++;
        }

        System.out.println("\nExam submitted successfully.");
        System.out.println("Your score is: " + score + "/" + questions.size());

        Result result = new Result(student.getUserId(), examId, score, questions.size());
        boolean saved = resultDAO.saveResult(result);
        System.out.println(saved ? "Result saved successfully." : "Result could not be saved.");
    }

    private void viewMyResults(User student) {
        System.out.println("\n========== My Results ==========");
        List<Result> results = resultDAO.getResultsByUserId(student.getUserId());

        if (results.isEmpty()) {
            System.out.println("No results found.");
            return;
        }

        for (Result result : results) {
            System.out.println("Exam: " + result.getExamName()
                    + " | Score: " + result.getScore() + "/" + result.getTotalQuestions()
                    + " | Date: " + result.getExamDate());
        }
    }
}
