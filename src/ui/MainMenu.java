package ui;

import java.util.Scanner;

import enums.Role;
import model.User;
import service.UserService;

public class MainMenu {

    private Scanner scanner = new Scanner(System.in);
    private UserService userService = new UserService();

    public void start() {

        while (true) {

            System.out.println("\n========== CODEQUEST ==========");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter Choice : ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    register();
                    break;

                case 2:
                    login();
                    break;

                case 3:
                    System.out.println("Thank you for using CodeQuest.");
                    return;

                default:
                    System.out.println("Invalid Choice.");
            }

        }

    }

    private void register() {

        System.out.println("\n========== REGISTER ==========");

        System.out.print("Name : ");
        String name = scanner.nextLine();

        System.out.print("Email : ");
        String email = scanner.nextLine();

        System.out.print("Password : ");
        String password = scanner.nextLine();

        System.out.print("Role (ADMIN/STUDENT) : ");
        String roleInput = scanner.nextLine().toUpperCase();

        Role role;

        try {

            role = Role.valueOf(roleInput);

        } catch (IllegalArgumentException e) {

            System.out.println("Invalid Role.");
            return;
        }

        User user = new User(name, email, password, role);

        if (userService.registerUser(user)) {

            System.out.println("Registration Successful.");

        } else {

            System.out.println("Registration Failed.");

        }

    }

    private void login() {

        System.out.println("\n========== LOGIN ==========");

        System.out.print("Email : ");
        String email = scanner.nextLine();

        System.out.print("Password : ");
        String password = scanner.nextLine();

        User user = userService.loginUser(email, password);

        if (user == null) {

            System.out.println("Invalid Email or Password.");
            return;

        }

        System.out.println("\nWelcome, " + user.getName() + "!");

        if (user.getRole() == Role.ADMIN) {

            AdminMenu adminMenu = new AdminMenu(user);
            adminMenu.start();
        
        } else {
        
            StudentMenu studentMenu = new StudentMenu(user);
            studentMenu.start();
        
        }

    }

}