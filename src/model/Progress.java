package model;

import java.sql.Timestamp;

public class Progress {

    private int progressId;
    private int userId;
    private int problemId;
    private boolean completed;
    private Timestamp completedAt;

    public Progress() {
    }

    public Progress(int userId, int problemId, boolean completed) {
        this.userId = userId;
        this.problemId = problemId;
        this.completed = completed;
    }

    public Progress(int progressId, int userId, int problemId,
            boolean completed, Timestamp completedAt) {

        this.progressId = progressId;
        this.userId = userId;
        this.problemId = problemId;
        this.completed = completed;
        this.completedAt = completedAt;
    }

    public int getProgressId() {
        return progressId;
    }

    public void setProgressId(int progressId) {
        this.progressId = progressId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getProblemId() {
        return problemId;
    }

    public void setProblemId(int problemId) {
        this.problemId = problemId;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public Timestamp getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(Timestamp completedAt) {
        this.completedAt = completedAt;
    }

    @Override
    public String toString() {

        return "Problem ID : " + problemId +
                "\nCompleted : " + completed +
                "\nCompleted At : " + completedAt;

    }

}