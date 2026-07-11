package model;

public class Topic {

    private int topicId;
    private String topicName;

    // Default Constructor
    public Topic() {
    }

    // Constructor without ID
    public Topic(String topicName) {
        this.topicName = topicName;
    }

    // Constructor with ID
    public Topic(int topicId, String topicName) {
        this.topicId = topicId;
        this.topicName = topicName;
    }

    // Getters

    public int getTopicId() {
        return topicId;
    }

    public String getTopicName() {
        return topicName;
    }

    // Setters

    public void setTopicId(int topicId) {
        this.topicId = topicId;
    }

    public void setTopicName(String topicName) {
        this.topicName = topicName;
    }

    @Override
    public String toString() {

        return topicId + ". " + topicName;

    }
}