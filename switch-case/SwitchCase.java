/* SWITCH CASE | Java revision
 * Ek selector ke multiple discrete choices handle karne ke liye switch useful hai.
 * Classic switch supports byte, short, char, int, their wrappers, String, enum.
 * Classic constant cases do not support long, float, double or boolean selectors.
 * Java 21 pattern switch also supports reference types and type patterns.
 * Case labels must be compatible, unique constants (or valid patterns).
 * Classic colon syntax: break nahi lagaya to next case mein fall-through hota hai.
 * default optional in traditional statement; no match means no action.
 * Arrow syntax and switch expressions are standard since Java 14.
 * Arrow cases don't fall through; expression must be exhaustive.
 * yield block se switch expression ki value deta hai, return method se exit karta hai.
 */
public class SwitchCase {
    public static void main(String[] args) {
        int day = 3;
        switch (day) {
            case 1: System.out.println("Monday"); break;
            case 2: System.out.println("Tuesday"); break;
            case 3: System.out.println("Wednesday"); break;
            case 4: System.out.println("Thursday"); break;
            case 5: System.out.println("Friday"); break;
            case 6: case 7: System.out.println("Weekend"); break;
            default: System.out.println("Invalid day");
        }
        // Intentional fall-through: prints A then B.
        switch (1) {
            case 1: System.out.println("A");
            case 2: System.out.println("B"); break;
            default: System.out.println("C");
        }
        // Modern switch statement with grouped labels.
        switch (day) {
            case 1, 2, 3, 4, 5 -> System.out.println("Weekday");
            case 6, 7 -> System.out.println("Weekend");
            default -> System.out.println("Invalid");
        }
        // Switch expression returns a value.
        String type = switch (day) {
            case 1, 2, 3, 4, 5 -> "Working day";
            case 6, 7 -> "Holiday";
            default -> "Invalid";
        };
        System.out.println(type);
        String operation = "/";
        int a = 10, b = 2;
        double result = switch (operation) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> {
                if (b == 0) throw new ArithmeticException("Cannot divide by zero");
                yield (double) a / b;
            }
            default -> throw new IllegalArgumentException("Unknown operator");
        };
        System.out.println(result); // 5.0
    }
}
/* Common mistakes:
 * String case matching is case-sensitive and based on content.
 * Traditional switch on null String/wrapper/enum throws NullPointerException;
 * Java 21 permits explicit case null for suitable reference selectors.
 * case x > 5 is not a valid classic constant case; ranges ke liye if-else use karo.
 * Colon cases share switch block scope; braces can isolate local declarations.
 * Practice: 1. Menu-driven calculator. 2. Month number -> month name.
 * 3. Vowel or consonant using grouped cases (validate alphabet first).
 * 4. Predict output of fall-through example above. 5. Rewrite classic day switch
 * using an expression. Check 4: A then B, because first case has no break.
 */
