package ui;

import dao.TopicDAO;
import enums.Difficulty;
import model.Problem;
import model.Topic;
import model.User;
import service.ProblemService;

import java.util.List;
import java.util.Scanner;

public class AdminMenu {

    private Scanner scanner = new Scanner(System.in);

    private ProblemService problemService = new ProblemService();
    private TopicDAO topicDAO = new TopicDAO();

    private User loggedInUser;

    public AdminMenu(User loggedInUser) {
        this.loggedInUser = loggedInUser;
    }

    public void start() {

        while (true) {

            System.out.println("\n========== ADMIN DASHBOARD ==========");
            System.out.println("Welcome, " + loggedInUser.getName());

            System.out.println("1. Add Problem");
            System.out.println("2. View Problems");
            System.out.println("3. Search Problem");
            System.out.println("4. Update Problem");
            System.out.println("5. Delete Problem");
            System.out.println("6. Logout");

            System.out.print("\nEnter Choice : ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addProblem();
                    break;

                case 2:
                    viewProblems();
                    break;

                case 3:
                    searchProblem();
                    break;

                case 4:
                    updateProblem();
                    break;

                case 5:
                    deleteProblem();
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid Choice.");
            }

        }

    }

    // =========================================

    private void showTopics() {

        List<Topic> topics = topicDAO.getAllTopics();

        System.out.println("\n========== AVAILABLE TOPICS ==========");

        for (Topic topic : topics) {

            System.out.println(
                    topic.getTopicId()
                            + ". "
                            + topic.getTopicName());

        }

        System.out.println();

    }

    // =========================================

    private void addProblem() {

        System.out.println("\n========== ADD PROBLEM ==========");

        System.out.print("Title : ");
        String title = scanner.nextLine();

        System.out.print("Description : ");
        String description = scanner.nextLine();

        showTopics();

        System.out.print("Enter Topic ID : ");
        int topicId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Difficulty (EASY/MEDIUM/HARD) : ");

        Difficulty difficulty =
                Difficulty.valueOf(scanner.nextLine().toUpperCase());

        Problem problem = new Problem(

                title,
                description,
                difficulty,
                topicId

        );

        if (problemService.addProblem(problem)) {

            System.out.println("\nProblem Added Successfully.");

        } else {

            System.out.println("\nFailed To Add Problem.");

        }

    }

    // =========================================

    private void viewProblems() {

        List<Problem> problems = problemService.getAllProblems();

        if (problems.isEmpty()) {

            System.out.println("\nNo Problems Found.");

            return;

        }

        for (Problem problem : problems) {

            System.out.println("\n--------------------------------");

            System.out.println("Problem ID : "
                    + problem.getProblemId());

            System.out.println("Title : "
                    + problem.getTitle());

            System.out.println("Description : "
                    + problem.getDescription());

            System.out.println("Difficulty : "
                    + problem.getDifficulty());

            System.out.println("Topic : "
                    + problemService.getTopicName(
                            problem.getTopicId()));

        }

    }

    // =========================================

    private void searchProblem() {

        System.out.print("\nEnter Title Keyword : ");

        String keyword = scanner.nextLine();

        List<Problem> problems =
                problemService.searchProblem(keyword);

        if (problems.isEmpty()) {

            System.out.println("No Matching Problem Found.");

            return;

        }

        for (Problem problem : problems) {

            System.out.println("\n--------------------------------");

            System.out.println("Problem ID : "
                    + problem.getProblemId());

            System.out.println("Title : "
                    + problem.getTitle());

            System.out.println("Description : "
                    + problem.getDescription());

            System.out.println("Difficulty : "
                    + problem.getDifficulty());

            System.out.println("Topic : "
                    + problemService.getTopicName(
                            problem.getTopicId()));

        }

    }

    // =========================================

    private void updateProblem() {

        System.out.print("\nEnter Problem ID : ");

        int id = scanner.nextInt();
        scanner.nextLine();

        Problem oldProblem = problemService.getProblemById(id);

        if (oldProblem == null) {

            System.out.println("Problem Not Found.");

            return;

        }

        System.out.println("\nCurrent Details");

        System.out.println("Title : " + oldProblem.getTitle());

        System.out.println("Description : " + oldProblem.getDescription());

        System.out.println("Difficulty : " + oldProblem.getDifficulty());

        System.out.println("Topic : "
                + problemService.getTopicName(oldProblem.getTopicId()));

        System.out.println();

        System.out.print("New Title : ");
        String title = scanner.nextLine();

        System.out.print("New Description : ");
        String description = scanner.nextLine();

        showTopics();

        System.out.print("Enter New Topic ID : ");
        int topicId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Difficulty (EASY/MEDIUM/HARD) : ");

        Difficulty difficulty =
                Difficulty.valueOf(scanner.nextLine().toUpperCase());

        Problem updatedProblem = new Problem(

                id,
                title,
                description,
                difficulty,
                topicId

        );

        if (problemService.updateProblem(updatedProblem)) {

            System.out.println("\nProblem Updated Successfully.");

        } else {

            System.out.println("\nUpdate Failed.");

        }

    }

    // =========================================

    private void deleteProblem() {

        System.out.print("\nEnter Problem ID : ");

        int id = scanner.nextInt();
        scanner.nextLine();

        if (problemService.deleteProblem(id)) {

            System.out.println("\nProblem Deleted Successfully.");

        } else {

            System.out.println("\nProblem Not Found.");

        }

    }

}