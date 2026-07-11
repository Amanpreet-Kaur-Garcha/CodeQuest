package dao;

import database.DBConnection;
import enums.SubmissionStatus;
import model.Submission;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SubmissionDAO {

    // ==========================
    // Submit Solution
    // ==========================

    public boolean submitSolution(Submission submission) {

        String query = """
                INSERT INTO submissions(user_id, problem_id, solution, status)
                VALUES (?, ?, ?, ?)
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            preparedStatement.setInt(1, submission.getUserId());
            preparedStatement.setInt(2, submission.getProblemId());
            preparedStatement.setString(3, submission.getSolution());
            preparedStatement.setString(4, submission.getStatus().name());

            int rows = preparedStatement.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }

    // ==========================
    // View My Submissions
    // ==========================

    public List<Submission> getSubmissionsByUser(int userId) {

        List<Submission> submissions = new ArrayList<>();

        String query = """
                SELECT *
                FROM submissions
                WHERE user_id = ?
                ORDER BY submitted_at DESC
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            preparedStatement.setInt(1, userId);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                Submission submission = new Submission(

                        resultSet.getInt("submission_id"),
                        resultSet.getInt("user_id"),
                        resultSet.getInt("problem_id"),
                        resultSet.getString("solution"),
                        SubmissionStatus.valueOf(
                                resultSet.getString("status").toUpperCase()
                        ),
                        resultSet.getTimestamp("submitted_at")

                );

                submissions.add(submission);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return submissions;

    }

}