package auth;

import java.util.Scanner;

public class AuthService {
    private UserDAO userDAO;

    public static class LoginData {
        private String username;
        private String role;

        public LoginData(String username, String role) {
            this.username = username;
            this.role = role;
        }

        public String getUsername() {
            return username;
        }

        public String getRole() {
            return role;
        }
    }

    public AuthService() {
        userDAO = new UserDAO();
    }

    // Register user and save username/password/role in file
    public void register(Scanner scanner) {
        try {
            System.out.print("Enter new username: ");
            String username = scanner.nextLine();

            System.out.print("Enter new password: ");
            String password = scanner.nextLine();

            System.out.print("Enter role (teacher/student): ");
            String role = scanner.nextLine().toLowerCase();

            if (username.trim().length() == 0 || password.trim().length() == 0) {
                System.out.println("Username or password cannot be empty.");
                return;
            }

            if (!role.equals("teacher") && !role.equals("student")) {
                System.out.println("Role must be teacher or student.");
                return;
            }

            if (userDAO.userExists(username)) {
                System.out.println("User already exists.");
                return;
            }

            boolean saved = userDAO.saveUser(username, password, role);
            if (saved) {
                System.out.println("Registration successful.");
            } else {
                System.out.println("Registration failed.");
            }
        } catch (Exception e) {
            System.out.println("Error during registration.");
        }
    }

    // Login by checking file data
    public LoginData login(Scanner scanner) {
        try {
            System.out.print("Enter username: ");
            String username = scanner.nextLine();

            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            String role = userDAO.checkLogin(username, password);
            if (role != null) {
                System.out.println("Login successful.");
                return new LoginData(username, role);
            } else {
                System.out.println("Invalid username or password.");
            }
        } catch (Exception e) {
            System.out.println("Error during login.");
        }

        return null;
    }
}
