package dao;

import database.DBConnection;
import enums.Difficulty;
import model.Problem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProblemDAO {

    // =========================
    // Add Problem
    // =========================
    public boolean addProblem(Problem problem) {

        String query = "INSERT INTO problems(title, description, difficulty, topic_id) VALUES (?, ?, ?, ?)";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            preparedStatement.setString(1, problem.getTitle());
            preparedStatement.setString(2, problem.getDescription());
            preparedStatement.setString(3, problem.getDifficulty().name());
            preparedStatement.setInt(4, problem.getTopicId());

            int rows = preparedStatement.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return false;
    }

    // =========================
    // View All Problems
    // =========================
    public List<Problem> getAllProblems() {

        List<Problem> problems = new ArrayList<>();

        String query = "SELECT * FROM problems ORDER BY problem_id";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                ResultSet resultSet = preparedStatement.executeQuery();
        ) {

            while (resultSet.next()) {

                Problem problem = new Problem(

                        resultSet.getInt("problem_id"),
                        resultSet.getString("title"),
                        resultSet.getString("description"),
                        Difficulty.valueOf(
                            resultSet.getString("difficulty").toUpperCase()
                        ),
                        resultSet.getInt("topic_id")

                );

                problems.add(problem);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return problems;

    }

    // =========================
    // Get Problem By ID
    // =========================
    public Problem getProblemById(int id) {

        String query = "SELECT * FROM problems WHERE problem_id=?";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            preparedStatement.setInt(1, id);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                return new Problem(

                        resultSet.getInt("problem_id"),
                        resultSet.getString("title"),
                        resultSet.getString("description"),
                        Difficulty.valueOf(
                            resultSet.getString("difficulty").toUpperCase()
                        ),
                        resultSet.getInt("topic_id")

                );

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return null;

    }

    // =========================
    // Update Problem
    // =========================
    public boolean updateProblem(Problem problem) {

        String query = """
                UPDATE problems
                SET title=?,
                    description=?,
                    difficulty=?,
                    topic_id=?
                WHERE problem_id=?
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            preparedStatement.setString(1, problem.getTitle());
            preparedStatement.setString(2, problem.getDescription());
            preparedStatement.setString(3, problem.getDifficulty().name());
            preparedStatement.setInt(4, problem.getTopicId());
            preparedStatement.setInt(5, problem.getProblemId());

            int rows = preparedStatement.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }

    // =========================
    // Delete Problem
    // =========================
    public boolean deleteProblem(int id) {

        String query = "DELETE FROM problems WHERE problem_id=?";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            preparedStatement.setInt(1, id);

            return preparedStatement.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }

    // =========================
    // Search Problem
    // =========================
    public List<Problem> searchProblem(String keyword) {

        List<Problem> problems = new ArrayList<>();

        String query = "SELECT * FROM problems WHERE title LIKE ?";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            preparedStatement.setString(1, "%" + keyword + "%");

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                problems.add(

                        new Problem(

                                resultSet.getInt("problem_id"),
                                resultSet.getString("title"),
                                resultSet.getString("description"),
                                Difficulty.valueOf(
                                    resultSet.getString("difficulty").toUpperCase()
                                ),
                                resultSet.getInt("topic_id")

                        )

                );

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return problems;

    }

    // =========================
    // Get Topic Name
    // =========================
    public String getTopicName(int topicId) {

        String query = "SELECT topic_name FROM topics WHERE topic_id = ?";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            preparedStatement.setInt(1, topicId);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                return resultSet.getString("topic_name");

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return "Unknown";

    }

}