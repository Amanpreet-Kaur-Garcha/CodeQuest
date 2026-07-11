package service;

import dao.SubmissionDAO;
import model.Submission;
import model.Progress;

import java.util.List;

public class SubmissionService {

    private SubmissionDAO submissionDAO = new SubmissionDAO();
    private ProgressService progressService = new ProgressService();

    // ==========================
    // Submit Solution
    // ==========================

    

    public boolean submitSolution(Submission submission) {

        if (submission.getProblemId() <= 0) {
    
            System.out.println("Invalid Problem ID.");
            return false;
    
        }
    
        if (submission.getSolution().isBlank()) {
    
            System.out.println("Solution cannot be empty.");
            return false;
    
        }
    
        if (submission.getStatus() == null) {
    
            System.out.println("Invalid Status.");
            return false;
    
        }
    
        boolean submitted = submissionDAO.submitSolution(submission);
    
        if (submitted) {
    
            Progress progress = new Progress(
    
                    submission.getUserId(),
                    submission.getProblemId(),
                    true
    
            );
    
            progressService.saveProgress(progress);
    
        }
    
        return submitted;
    
    }

    // ==========================
    // View My Submissions
    // ==========================

    public List<Submission> getMySubmissions(int userId) {

        return submissionDAO.getSubmissionsByUser(userId);

    }

}