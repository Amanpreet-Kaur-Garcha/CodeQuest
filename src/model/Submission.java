package model;

import enums.SubmissionStatus;

import java.sql.Timestamp;

public class Submission {

    private int submissionId;
    private int userId;
    private int problemId;
    private String solution;
    private SubmissionStatus status;
    private Timestamp submittedAt;

    public Submission() {
    }

    public Submission(int userId, int problemId, String solution, SubmissionStatus status) {
        this.userId = userId;
        this.problemId = problemId;
        this.solution = solution;
        this.status = status;
    }

    public Submission(int submissionId, int userId, int problemId,
                      String solution, SubmissionStatus status,
                      Timestamp submittedAt) {

        this.submissionId = submissionId;
        this.userId = userId;
        this.problemId = problemId;
        this.solution = solution;
        this.status = status;
        this.submittedAt = submittedAt;
    }

    public int getSubmissionId() {
        return submissionId;
    }

    public void setSubmissionId(int submissionId) {
        this.submissionId = submissionId;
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

    public String getSolution() {
        return solution;
    }

    public void setSolution(String solution) {
        this.solution = solution;
    }

    public SubmissionStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionStatus status) {
        this.status = status;
    }

    public Timestamp getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(Timestamp submittedAt) {
        this.submittedAt = submittedAt;
    }

    @Override
    public String toString() {

        return "\nSubmission ID : " + submissionId +
                "\nUser ID : " + userId +
                "\nProblem ID : " + problemId +
                "\nStatus : " + status +
                "\nSubmitted At : " + submittedAt;
    }
}