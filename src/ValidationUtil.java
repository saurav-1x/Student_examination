public class ValidationUtil {
    private ValidationUtil() {
    }

    public static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static boolean isValidEmail(String email) {
        if (isBlank(email) || email.length() > 254) {
            return false;
        }

        String[] parts = email.split("@", -1);
        if (parts.length != 2) {
            return false;
        }

        String local = parts[0];
        String domain = parts[1];
        if (local.length() > 64 || !local.matches("[A-Za-z0-9+_.-]+")
                || local.startsWith(".") || local.endsWith(".") || local.contains("..")) {
            return false;
        }

        // A public email domain has dotted, nonempty DNS labels.
        String[] labels = domain.split("\\.", -1);
        if (labels.length < 2) {
            return false;
        }
        for (String label : labels) {
            if (label.length() > 63 || !label.matches("[A-Za-z0-9](?:[A-Za-z0-9-]*[A-Za-z0-9])?")) {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidOption(String answer) {
        return !isBlank(answer) && answer.trim().toUpperCase().matches("[ABCD]");
    }
}
