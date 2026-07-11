package service;

import dao.ProgressDAO;
import model.Progress;

public class ProgressService {

    private ProgressDAO progressDAO = new ProgressDAO();

    // ==========================
    // Save Progress
    // ==========================

    public boolean saveProgress(Progress progress) {

        if (progress.getUserId() <= 0) {

            System.out.println("Invalid User.");
            return false;

        }

        if (progress.getProblemId() <= 0) {

            System.out.println("Invalid Problem.");
            return false;

        }

        return progressDAO.saveProgress(progress);

    }

    // ==========================
    // Total Solved
    // ==========================

    public int totalSolved(int userId) {

        return progressDAO.totalSolved(userId);

    }

}