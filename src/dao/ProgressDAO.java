package dao;

import database.DBConnection;
import model.Progress;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProgressDAO {

    // ===================================
    // Save Progress
    // ===================================

    public boolean saveProgress(Progress progress) {

        String checkQuery =
                "SELECT * FROM progress WHERE user_id=? AND problem_id=?";

        try (

                Connection connection = DBConnection.getConnection();

                PreparedStatement checkStatement =
                        connection.prepareStatement(checkQuery);

        ) {

            checkStatement.setInt(1, progress.getUserId());
            checkStatement.setInt(2, progress.getProblemId());

            ResultSet resultSet = checkStatement.executeQuery();

            if (resultSet.next()) {

                return true;

            }

            String insertQuery = """
                    INSERT INTO progress(user_id,problem_id,completed,completed_at)
                    VALUES(?,?,?,NOW())
                    """;

            PreparedStatement insertStatement =
                    connection.prepareStatement(insertQuery);

            insertStatement.setInt(1, progress.getUserId());
            insertStatement.setInt(2, progress.getProblemId());
            insertStatement.setBoolean(3, progress.isCompleted());

            return insertStatement.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }

    // ===================================
    // Count Solved
    // ===================================

    public int totalSolved(int userId) {

        String query =
                "SELECT COUNT(*) FROM progress WHERE user_id=? AND completed=true";

        try (

                Connection connection = DBConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(query);

        ) {

            preparedStatement.setInt(1, userId);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                return resultSet.getInt(1);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return 0;

    }

}