import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            AuthService authService = new AuthService();
            StudentService studentService = new StudentService();
            AdminService adminService = new AdminService();

            int choice;

            do {
                printWelcomeMenu();
                choice = InputUtil.readInt(scanner, "Enter your choice: ");

                switch (choice) {
                    case 1:
                        User student = authService.loginStudent(scanner);
                        if (student != null) {
                            studentService.showStudentMenu(scanner, student);
                        }
                        break;
                    case 2:
                        authService.registerStudent(scanner);
                        break;
                    case 3:
                        User admin = authService.loginAdmin(scanner);
                        if (admin != null) {
                            adminService.showAdminMenu(scanner, admin);
                        }
                        break;
                    case 4:
                        System.out.println("Thank you for using the Online Examination System.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please select from the menu.");
                }
            } while (choice != 4);
        } catch (InputUtil.InputClosedException exception) {
            System.out.println("\nInput closed. Exiting.");
        }
    }

    private static void printWelcomeMenu() {
        System.out.println("\n========================================");
        System.out.println("       ONLINE EXAMINATION SYSTEM");
        System.out.println("========================================");
        System.out.println("1. Student Login");
        System.out.println("2. Student Registration");
        System.out.println("3. Admin Login");
        System.out.println("4. Exit");
    }
}
