package model;

import enums.Difficulty;

public class Problem {

    private int problemId;
    private String title;
    private String description;
    private Difficulty difficulty;
    private int topicId;

    // Default Constructor
    public Problem() {
    }

    // Constructor without ID
    public Problem(String title,
                   String description,
                   Difficulty difficulty,
                   int topicId) {

        this.title = title;
        this.description = description;
        this.difficulty = difficulty;
        this.topicId = topicId;
    }

    // Constructor with ID
    public Problem(int problemId,
                   String title,
                   String description,
                   Difficulty difficulty,
                   int topicId) {

        this.problemId = problemId;
        this.title = title;
        this.description = description;
        this.difficulty = difficulty;
        this.topicId = topicId;
    }

    // Getters

    public int getProblemId() {
        return problemId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public int getTopicId() {
        return topicId;
    }

    // Setters

    public void setProblemId(int problemId) {
        this.problemId = problemId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public void setTopicId(int topicId) {
        this.topicId = topicId;
    }

    @Override
    public String toString() {

        return "\n========================================" +
               "\nProblem ID : " + problemId +
               "\nTitle      : " + title +
               "\nDifficulty : " + difficulty +
               "\nTopic ID   : " + topicId +
               "\nDescription: " + description +
               "\n========================================";
    }
}