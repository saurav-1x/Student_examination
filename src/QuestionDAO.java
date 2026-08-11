import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class QuestionDAO {
    public boolean addQuestion(Question question) {
        String query = "INSERT INTO questions (exam_id, question_text, option_a, option_b, option_c, option_d, correct_answer) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, question.getExamId());
            preparedStatement.setString(2, question.getQuestionText());
            preparedStatement.setString(3, question.getOptionA());
            preparedStatement.setString(4, question.getOptionB());
            preparedStatement.setString(5, question.getOptionC());
            preparedStatement.setString(6, question.getOptionD());
            preparedStatement.setString(7, question.getCorrectAnswer());

            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException exception) {
            System.out.println("Unable to add question: " + exception.getMessage());
            return false;
        }
    }

    public List<Question> getQuestionsByExamId(int examId) {
        List<Question> questions = new ArrayList<>();
        String query = "SELECT question_id, exam_id, question_text, option_a, option_b, option_c, option_d, correct_answer "
                + "FROM questions WHERE exam_id = ? ORDER BY question_id";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, examId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    questions.add(mapQuestion(resultSet));
                }
            }
        } catch (SQLException exception) {
            System.out.println("Unable to fetch questions: " + exception.getMessage());
        }

        return questions;
    }

    public List<Question> getAllQuestions() {
        List<Question> questions = new ArrayList<>();
        String query = "SELECT question_id, exam_id, question_text, option_a, option_b, option_c, option_d, correct_answer "
                + "FROM questions ORDER BY exam_id, question_id";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                questions.add(mapQuestion(resultSet));
            }
        } catch (SQLException exception) {
            System.out.println("Unable to fetch questions: " + exception.getMessage());
        }

        return questions;
    }

    public Question getQuestionById(int questionId) {
        String query = "SELECT question_id, exam_id, question_text, option_a, option_b, option_c, option_d, correct_answer "
                + "FROM questions WHERE question_id = ?";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, questionId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return mapQuestion(resultSet);
                }
            }
        } catch (SQLException exception) {
            System.out.println("Unable to fetch question: " + exception.getMessage());
        }

        return null;
    }

    public boolean updateQuestion(Question question) {
        String query = "UPDATE questions SET exam_id = ?, question_text = ?, option_a = ?, option_b = ?, option_c = ?, "
                + "option_d = ?, correct_answer = ? WHERE question_id = ?";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, question.getExamId());
            preparedStatement.setString(2, question.getQuestionText());
            preparedStatement.setString(3, question.getOptionA());
            preparedStatement.setString(4, question.getOptionB());
            preparedStatement.setString(5, question.getOptionC());
            preparedStatement.setString(6, question.getOptionD());
            preparedStatement.setString(7, question.getCorrectAnswer());
            preparedStatement.setInt(8, question.getQuestionId());

            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException exception) {
            System.out.println("Unable to update question: " + exception.getMessage());
            return false;
        }
    }

    public boolean deleteQuestion(int questionId) {
        String query = "DELETE FROM questions WHERE question_id = ?";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, questionId);
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException exception) {
            System.out.println("Unable to delete question: " + exception.getMessage());
            return false;
        }
    }

    private Question mapQuestion(ResultSet resultSet) throws SQLException {
        return new Question(
                resultSet.getInt("question_id"),
                resultSet.getInt("exam_id"),
                resultSet.getString("question_text"),
                resultSet.getString("option_a"),
                resultSet.getString("option_b"),
                resultSet.getString("option_c"),
                resultSet.getString("option_d"),
                resultSet.getString("correct_answer"));
    }
}
