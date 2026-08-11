import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ResultDAO {
    public boolean saveResult(Result result) {
        String query = "INSERT INTO results (user_id, exam_id, score, total_questions) VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, result.getUserId());
            preparedStatement.setInt(2, result.getExamId());
            preparedStatement.setInt(3, result.getScore());
            preparedStatement.setInt(4, result.getTotalQuestions());

            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException exception) {
            System.out.println("Unable to save result: " + exception.getMessage());
            return false;
        }
    }

    public List<Result> getResultsByUserId(int userId) {
        List<Result> results = new ArrayList<>();
        String query = "SELECT r.result_id, r.user_id, r.exam_id, e.exam_name, r.score, r.total_questions, "
                + "DATE_FORMAT(r.exam_date, '%Y-%m-%d %H:%i:%s') AS exam_date "
                + "FROM results r INNER JOIN exams e ON r.exam_id = e.exam_id "
                + "WHERE r.user_id = ? ORDER BY r.exam_date DESC";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, userId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    Result result = new Result();
                    result.setResultId(resultSet.getInt("result_id"));
                    result.setUserId(resultSet.getInt("user_id"));
                    result.setExamId(resultSet.getInt("exam_id"));
                    result.setExamName(resultSet.getString("exam_name"));
                    result.setScore(resultSet.getInt("score"));
                    result.setTotalQuestions(resultSet.getInt("total_questions"));
                    result.setExamDate(resultSet.getString("exam_date"));
                    results.add(result);
                }
            }
        } catch (SQLException exception) {
            System.out.println("Unable to fetch results: " + exception.getMessage());
        }

        return results;
    }

    public List<Result> getAllStudentResults() {
        List<Result> results = new ArrayList<>();
        String query = "SELECT r.result_id, r.user_id, r.exam_id, u.name AS student_name, e.exam_name, r.score, "
                + "r.total_questions, DATE_FORMAT(r.exam_date, '%Y-%m-%d %H:%i:%s') AS exam_date "
                + "FROM results r "
                + "INNER JOIN users u ON r.user_id = u.user_id "
                + "INNER JOIN exams e ON r.exam_id = e.exam_id "
                + "ORDER BY r.exam_date DESC";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                Result result = new Result();
                result.setResultId(resultSet.getInt("result_id"));
                result.setUserId(resultSet.getInt("user_id"));
                result.setExamId(resultSet.getInt("exam_id"));
                result.setStudentName(resultSet.getString("student_name"));
                result.setExamName(resultSet.getString("exam_name"));
                result.setScore(resultSet.getInt("score"));
                result.setTotalQuestions(resultSet.getInt("total_questions"));
                result.setExamDate(resultSet.getString("exam_date"));
                results.add(result);
            }
        } catch (SQLException exception) {
            System.out.println("Unable to fetch student results: " + exception.getMessage());
        }

        return results;
    }
}
