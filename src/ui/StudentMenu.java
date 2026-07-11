package ui;

import java.util.List;
import java.util.Scanner;

import enums.SubmissionStatus;
import model.Problem;
import model.Submission;
import model.User;
import service.ProblemService;
import service.SubmissionService;
import service.ProgressService;

public class StudentMenu {

    private Scanner scanner = new Scanner(System.in);

    private User loggedInUser;

    private ProblemService problemService = new ProblemService();
    private SubmissionService submissionService = new SubmissionService();
    private ProgressService progressService = new ProgressService();

    public StudentMenu(User loggedInUser) {
        this.loggedInUser = loggedInUser;
    }

    public void start() {

        while (true) {

            System.out.println("\n========== STUDENT DASHBOARD ==========");
            System.out.println("Welcome, " + loggedInUser.getName());

            System.out.println("1. View Problems");
            System.out.println("2. Submit Solution");
            System.out.println("3. View My Submissions");
            System.out.println("4. View Progress");
            System.out.println("5. Logout");

            System.out.print("\nEnter Choice : ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    viewProblems();
                    break;

                case 2:
                    submitSolution();
                    break;

                case 3:
                    viewMySubmissions();
                    break;

                case 4:
                    viewProgress();
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid Choice.");
            }

        }

    }

    // =========================================

    private void viewProblems() {

        List<Problem> problems = problemService.getAllProblems();

        if (problems.isEmpty()) {

            System.out.println("\nNo Problems Available.");
            return;

        }

        for (Problem problem : problems) {

            System.out.println("\n--------------------------------");

            System.out.println("Problem ID : " + problem.getProblemId());
            System.out.println("Title : " + problem.getTitle());
            System.out.println("Description : " + problem.getDescription());
            System.out.println("Difficulty : " + problem.getDifficulty());

            System.out.println("Topic : "
                    + problemService.getTopicName(problem.getTopicId()));

        }

    }

    // =========================================

    private void submitSolution() {

        System.out.println("\n========== SUBMIT SOLUTION ==========");

        System.out.print("Problem ID : ");
        int problemId = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Write Your Solution :");

        String solution = scanner.nextLine();

        System.out.println();

        System.out.println("1. SOLVED");
        System.out.println("2. ATTEMPTED");

        System.out.print("Choose Status : ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        SubmissionStatus status;

        if (choice == 1) {

            status = SubmissionStatus.SOLVED;

        } else {

            status = SubmissionStatus.ATTEMPTED;

        }

        Submission submission = new Submission(

                loggedInUser.getUserId(),
                problemId,
                solution,
                status

        );

        if (submissionService.submitSolution(submission)) {

            System.out.println("\nSolution Submitted Successfully.");

        } else {

            System.out.println("\nSubmission Failed.");

        }

    }

    // =========================================

    private void viewMySubmissions() {

        List<Submission> submissions =
                submissionService.getMySubmissions(loggedInUser.getUserId());

        if (submissions.isEmpty()) {

            System.out.println("\nNo Submissions Found.");

            return;

        }

        for (Submission submission : submissions) {

            System.out.println("\n--------------------------------");

            System.out.println("Submission ID : "
                    + submission.getSubmissionId());

            System.out.println("Problem ID : "
                    + submission.getProblemId());

            System.out.println("Status : "
                    + submission.getStatus());

            System.out.println("Submitted At : "
                    + submission.getSubmittedAt());

        }

    }


    private void viewProgress() {

        System.out.println("\n========== MY PROGRESS ==========");
    
        int solved = progressService.totalSolved(loggedInUser.getUserId());
    
        System.out.println("Problems Solved : " + solved);
    
    }

}