import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ExamDAO {
    public boolean addExam(Exam exam) {
        String query = "INSERT INTO exams (exam_name, duration) VALUES (?, ?)";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, exam.getExamName());
            preparedStatement.setInt(2, exam.getDuration());
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException exception) {
            System.out.println("Unable to add exam: " + exception.getMessage());
            return false;
        }
    }

    public List<Exam> getAllExams() {
        List<Exam> exams = new ArrayList<>();
        String query = "SELECT exam_id, exam_name, duration FROM exams ORDER BY exam_id";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                exams.add(new Exam(
                        resultSet.getInt("exam_id"),
                        resultSet.getString("exam_name"),
                        resultSet.getInt("duration")));
            }
        } catch (SQLException exception) {
            System.out.println("Unable to fetch exams: " + exception.getMessage());
        }

        return exams;
    }

    public Exam getExamById(int examId) {
        String query = "SELECT exam_id, exam_name, duration FROM exams WHERE exam_id = ?";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, examId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return new Exam(
                            resultSet.getInt("exam_id"),
                            resultSet.getString("exam_name"),
                            resultSet.getInt("duration"));
                }
            }
        } catch (SQLException exception) {
            System.out.println("Unable to fetch exam: " + exception.getMessage());
        }

        return null;
    }
}
