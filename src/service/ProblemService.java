package service;

import dao.ProblemDAO;
import model.Problem;

import java.util.List;

public class ProblemService {

    private ProblemDAO problemDAO = new ProblemDAO();

    // ==========================
    // Add Problem
    // ==========================
    public boolean addProblem(Problem problem) {

        if (problem.getTitle().isBlank()) {

            System.out.println("Title cannot be empty.");
            return false;

        }

        if (problem.getDescription().isBlank()) {

            System.out.println("Description cannot be empty.");
            return false;

        }

        if (problem.getDifficulty() == null) {

            System.out.println("Please select a valid difficulty.");
            return false;

        }

        if (problem.getTopicId() <= 0) {

            System.out.println("Please select a valid topic.");
            return false;

        }

        return problemDAO.addProblem(problem);

    }

    // ==========================
    // View All Problems
    // ==========================
    public List<Problem> getAllProblems() {

        return problemDAO.getAllProblems();

    }

    // ==========================
    // Get Problem By ID
    // ==========================
    public Problem getProblemById(int id) {

        return problemDAO.getProblemById(id);

    }

    // ==========================
    // Update Problem
    // ==========================
    public boolean updateProblem(Problem problem) {

        if (problem.getTitle().isBlank()) {

            System.out.println("Title cannot be empty.");
            return false;

        }

        if (problem.getDescription().isBlank()) {

            System.out.println("Description cannot be empty.");
            return false;

        }

        if (problem.getDifficulty() == null) {

            System.out.println("Please select a valid difficulty.");
            return false;

        }

        if (problem.getTopicId() <= 0) {

            System.out.println("Please select a valid topic.");
            return false;

        }

        return problemDAO.updateProblem(problem);

    }

    // ==========================
    // Delete Problem
    // ==========================
    public boolean deleteProblem(int id) {

        return problemDAO.deleteProblem(id);

    }

    // ==========================
    // Search Problem
    // ==========================
    public List<Problem> searchProblem(String keyword) {

        return problemDAO.searchProblem(keyword);

    }

    public String getTopicName(int topicId) {

        return problemDAO.getTopicName(topicId);
    
    }

}