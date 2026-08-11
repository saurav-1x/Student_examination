import java.util.List;
import java.util.Scanner;

public class AdminService {
    private final ExamDAO examDAO;
    private final QuestionDAO questionDAO;
    private final ResultDAO resultDAO;

    public AdminService() {
        this.examDAO = new ExamDAO();
        this.questionDAO = new QuestionDAO();
        this.resultDAO = new ResultDAO();
    }

    public void showAdminMenu(Scanner scanner, User admin) {
        int choice;

        do {
            System.out.println("\n========== Admin Menu ==========");
            System.out.println("1. Add Exam");
            System.out.println("2. View Exams");
            System.out.println("3. Add Question");
            System.out.println("4. View Questions");
            System.out.println("5. Update Question");
            System.out.println("6. Delete Question");
            System.out.println("7. View Student Results");
            System.out.println("8. Logout");

            choice = InputUtil.readInt(scanner, "Enter your choice: ");

            switch (choice) {
                case 1:
                    addExam(scanner);
                    break;
                case 2:
                    viewExams();
                    break;
                case 3:
                    addQuestion(scanner);
                    break;
                case 4:
                    viewQuestions();
                    break;
                case 5:
                    updateQuestion(scanner);
                    break;
                case 6:
                    deleteQuestion(scanner);
                    break;
                case 7:
                    viewStudentResults();
                    break;
                case 8:
                    System.out.println("Admin logged out successfully.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 8);
    }

    private void addExam(Scanner scanner) {
        System.out.println("\n========== Add Exam ==========");
        String examName = InputUtil.readNonEmptyString(scanner, "Enter exam name: ");
        int duration = InputUtil.readInt(scanner, "Enter duration in minutes: ");

        if (duration <= 0) {
            System.out.println("Duration must be greater than 0.");
            return;
        }

        boolean added = examDAO.addExam(new Exam(examName, duration));
        System.out.println(added ? "Exam added successfully." : "Failed to add exam.");
    }

    private void viewExams() {
        System.out.println("\n========== Exam List ==========");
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

    private void addQuestion(Scanner scanner) {
        System.out.println("\n========== Add Question ==========");
        viewExams();

        int examId = InputUtil.readInt(scanner, "Enter exam ID for this question: ");
        if (examDAO.getExamById(examId) == null) {
            System.out.println("Exam not found.");
            return;
        }

        Question question = readQuestionDetails(scanner, examId, 0);
        boolean added = questionDAO.addQuestion(question);
        System.out.println(added ? "Question added successfully." : "Failed to add question.");
    }

    private void viewQuestions() {
        System.out.println("\n========== Question List ==========");
        List<Question> questions = questionDAO.getAllQuestions();

        if (questions.isEmpty()) {
            System.out.println("No questions available.");
            return;
        }

        for (Question question : questions) {
            printQuestion(question);
        }
    }

    private void updateQuestion(Scanner scanner) {
        System.out.println("\n========== Update Question ==========");
        viewQuestions();

        int questionId = InputUtil.readInt(scanner, "Enter question ID to update: ");
        Question existingQuestion = questionDAO.getQuestionById(questionId);

        if (existingQuestion == null) {
            System.out.println("Question not found.");
            return;
        }

        viewExams();
        int examId = InputUtil.readInt(scanner, "Enter new exam ID: ");
        if (examDAO.getExamById(examId) == null) {
            System.out.println("Exam not found.");
            return;
        }

        Question updatedQuestion = readQuestionDetails(scanner, examId, questionId);
        boolean updated = questionDAO.updateQuestion(updatedQuestion);
        System.out.println(updated ? "Question updated successfully." : "Failed to update question.");
    }

    private void deleteQuestion(Scanner scanner) {
        System.out.println("\n========== Delete Question ==========");
        viewQuestions();

        int questionId = InputUtil.readInt(scanner, "Enter question ID to delete: ");
        boolean deleted = questionDAO.deleteQuestion(questionId);
        System.out.println(deleted ? "Question deleted successfully." : "Question not found or deletion failed.");
    }

    private void viewStudentResults() {
        System.out.println("\n========== Student Results ==========");
        List<Result> results = resultDAO.getAllStudentResults();

        if (results.isEmpty()) {
            System.out.println("No results available.");
            return;
        }

        for (Result result : results) {
            System.out.println("Student: " + result.getStudentName()
                    + " | Exam: " + result.getExamName()
                    + " | Score: " + result.getScore() + "/" + result.getTotalQuestions()
                    + " | Date: " + result.getExamDate());
        }
    }

    private Question readQuestionDetails(Scanner scanner, int examId, int questionId) {
        String questionText = InputUtil.readNonEmptyString(scanner, "Enter question: ");
        String optionA = InputUtil.readNonEmptyString(scanner, "Enter option A: ");
        String optionB = InputUtil.readNonEmptyString(scanner, "Enter option B: ");
        String optionC = InputUtil.readNonEmptyString(scanner, "Enter option C: ");
        String optionD = InputUtil.readNonEmptyString(scanner, "Enter option D: ");
        String correctAnswer = InputUtil.readAnswerOption(scanner, "Enter correct answer (A/B/C/D): ");

        Question question = new Question(examId, questionText, optionA, optionB, optionC, optionD, correctAnswer);
        question.setQuestionId(questionId);
        return question;
    }

    private void printQuestion(Question question) {
        System.out.println("Question ID: " + question.getQuestionId() + " | Exam ID: " + question.getExamId());
        System.out.println("Question: " + question.getQuestionText());
        System.out.println("A. " + question.getOptionA());
        System.out.println("B. " + question.getOptionB());
        System.out.println("C. " + question.getOptionC());
        System.out.println("D. " + question.getOptionD());
        System.out.println("Correct Answer: " + question.getCorrectAnswer());
        System.out.println("----------------------------------------");
    }
}
