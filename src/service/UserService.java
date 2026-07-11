package service;

import dao.UserDAO;
import enums.Role;
import model.User;

public class UserService {

    private UserDAO userDAO = new UserDAO();

    public boolean registerUser(User user) {

        // Name Validation
        if (user.getName().isBlank()) {
            System.out.println("Name cannot be empty.");
            return false;
        }

        // Email Validation
        if (!user.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            System.out.println("Invalid Email Address.");
            return false;
        }

        // Duplicate Email
        if (userDAO.emailExists(user.getEmail())) {
            System.out.println("Email already registered.");
            return false;
        }

        // Password Validation
        if (user.getPassword().length() < 6) {
            System.out.println("Password must contain at least 6 characters.");
            return false;
        }

        // Role Validation
        if (user.getRole() != Role.ADMIN && user.getRole() != Role.STUDENT) {
            System.out.println("Invalid Role.");
            return false;
        }

        return userDAO.registerUser(user);
    }

    public User loginUser(String email, String password) {

        if (email.isBlank() || password.isBlank()) {
            System.out.println("Email and Password cannot be empty.");
            return null;
        }

        return userDAO.loginUser(email, password);
    }
}