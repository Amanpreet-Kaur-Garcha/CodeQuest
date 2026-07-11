package dao;

import database.DBConnection;
import model.Topic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TopicDAO {

    // Get All Topics
    public List<Topic> getAllTopics() {

        List<Topic> topics = new ArrayList<>();

        String query = "SELECT * FROM topics ORDER BY topic_name";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                ResultSet resultSet = preparedStatement.executeQuery();
        ) {

            while (resultSet.next()) {

                Topic topic = new Topic(

                        resultSet.getInt("topic_id"),
                        resultSet.getString("topic_name")

                );

                topics.add(topic);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return topics;

    }

    // Get Topic By ID
    public Topic getTopicById(int topicId) {

        String query = "SELECT * FROM topics WHERE topic_id = ?";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            preparedStatement.setInt(1, topicId);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                return new Topic(

                        resultSet.getInt("topic_id"),
                        resultSet.getString("topic_name")

                );

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return null;

    }

    // Get Topic Name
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

        return "";

    }

}