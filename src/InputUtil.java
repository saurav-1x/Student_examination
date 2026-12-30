import java.util.Scanner;

public class InputUtil {
    private InputUtil() {
    }

    public static final class InputClosedException extends RuntimeException {
        private static final long serialVersionUID = 1L;
    }

    private static String readLine(Scanner scanner) {
        if (!scanner.hasNextLine()) {
            throw new InputClosedException();
        }
        return scanner.nextLine().trim();
    }

    public static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String input = readLine(scanner);
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public static String readNonEmptyString(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String input = readLine(scanner);
            if (!ValidationUtil.isBlank(input)) {
                return input;
            }
            System.out.println("Input cannot be empty.");
        }
    }

    public static String readEmail(Scanner scanner, String message) {
        while (true) {
            String email = readNonEmptyString(scanner, message);
            if (ValidationUtil.isValidEmail(email)) {
                return email;
            }
            System.out.println("Please enter a valid email address.");
        }
    }

    public static String readAnswerOption(Scanner scanner, String message) {
        while (true) {
            String answer = readNonEmptyString(scanner, message).toUpperCase();
            if (ValidationUtil.isValidOption(answer)) {
                return answer;
            }
            System.out.println("Please enter only A, B, C, or D.");
        }
    }
}
