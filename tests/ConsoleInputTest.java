// No database or JDBC driver required. From the repository root:
// javac -d bin src/*.java tests/ConsoleInputTest.java
// java -cp bin ConsoleInputTest
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class ConsoleInputTest {
    private static void check(String name, String input, String... expected) {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(output));
            Main.main(new String[0]);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
        String actual = output.toString();
        for (String text : expected) {
            if (!actual.contains(text)) {
                throw new AssertionError(name + ": missing output: " + text);
            }
        }
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) {
        check("normal exit", "4\n", "Thank you for using");
        check("invalid number followed by exit", "abc\n4\n",
                "Please enter a valid number.", "Thank you for using");
        check("closed input at main menu", "", "Input closed. Exiting.");
        check("closed input after invalid number", "abc\n",
                "Please enter a valid number.", "Input closed. Exiting.");
        check("closed input during login", "1\nstudent@example.com\n",
                "Enter password:", "Input closed. Exiting.");
        check("closed input during registration", "2\nDummy Student\n",
                "Enter email:", "Input closed. Exiting.");
        System.out.println("All 6 console checks passed.");
    }
}
