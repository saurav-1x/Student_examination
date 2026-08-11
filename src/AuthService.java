import java.util.Scanner;

public class AuthService {
    private final UserDAO userDAO;

    public AuthService() {
        this.userDAO = new UserDAO();
    }

    public User registerStudent(Scanner scanner) {
        System.out.println("\n========== Student Registration ==========");

        String name = InputUtil.readNonEmptyString(scanner, "Enter name: ");
        String email = InputUtil.readEmail(scanner, "Enter email: ");
        String password = InputUtil.readNonEmptyString(scanner, "Enter password: ");

        if (userDAO.emailExists(email)) {
            System.out.println("This email is already registered. Please login instead.");
            return null;
        }

        User user = new User(name, email, password, "STUDENT");
        if (userDAO.registerStudent(user)) {
            System.out.println("Registration successful. You can now login.");
            return userDAO.login(email, password, "STUDENT");
        }

        System.out.println("Registration failed.");
        return null;
    }

    public User loginStudent(Scanner scanner) {
        return login(scanner, "STUDENT");
    }

    public User loginAdmin(Scanner scanner) {
        return login(scanner, "ADMIN");
    }

    private User login(Scanner scanner, String role) {
        System.out.println("\n========== " + role + " Login ==========");
        String email = InputUtil.readEmail(scanner, "Enter email: ");
        String password = InputUtil.readNonEmptyString(scanner, "Enter password: ");

        User user = userDAO.login(email, password, role);
        if (user == null) {
            System.out.println("Invalid email, password, or role.");
        } else {
            System.out.println("Login successful. Welcome, " + user.getName() + ".");
        }
        return user;
    }
}
