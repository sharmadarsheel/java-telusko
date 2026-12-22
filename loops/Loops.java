/* LOOPING STATEMENTS | Java revision
 * Loop repeated work ke liye use hota hai. Condition boolean honi chahiye.
 * for(initialization; condition; update): known iteration count ke liye useful.
 * while(condition): entry-controlled, zero ya more iterations.
 * do { ... } while(condition);: exit-controlled, at least one iteration.
 * Enhanced for: for(type item : arrayOrIterable), direct elements traverse karta hai.
 * break exits nearest loop/switch; continue skips current loop iteration.
 * Nested loops: inner loop har outer iteration mein repeat hota hai.
 * for mein continue update expression par jaata hai; while mein condition par.
 * Loop variable ka scope us loop/block tak ho sakta hai.
 */
public class Loops {
    public static void main(String[] args) {
        // Initialization once; condition before body; update after body.
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " "); // 1 2 3 4 5
        }
        System.out.println();
        int j = 5;
        while (j > 0) {
            System.out.print(j + " "); // 5 4 3 2 1
            j--; // update bhool gaye to infinite loop ho sakta hai
        }
        System.out.println();
        int k = 10;
        do {
            System.out.println(k); // 10, even though condition false
            k++;
        } while (k < 5); // semicolon required
        int[] nums = {2, 4, 6};
        int sum = 0;
        for (int n : nums) {
            sum += n;
        }
        System.out.println(sum); // 12
        for (int i = 1; i <= 10; i++) {
            if (i == 3) continue;
            if (i == 6) break;
            System.out.print(i + " "); // 1 2 4 5
        }
        System.out.println();
        // Nested loops: outer controls rows, inner controls columns.
        for (int row = 1; row <= 4; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        // Digit extraction: remainder gets last digit; division removes it.
        int number = 1234, digitSum = 0;
        while (number > 0) {
            digitSum += number % 10;
            number /= 10;
        }
        System.out.println(digitSum); // 10
        // Labeled break exits both loops here (use sparingly).
        outer: for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (r == 1 && c == 1) break outer;
            }
        }
    }
}
/* Common mistakes:
 * Off-by-one: array indices 0 to length-1; use i < arr.length.
 * Accidental semicolon after for/while creates empty body.
 * while continue se pehle update skip hua to loop stuck ho sakta hai.
 * Enhanced for mein primitive loop variable assign karne se array change nahi hota.
 * for(;;) and while(true) intentionally infinite; break can terminate them.
 * Complexity: n iterations O(n), two independent n loops nested O(n^2),
 * repeatedly halving a positive number O(log n). Sequential loops add costs.
 * Practice: 1. Sum 1..n. 2. Factorial (0! = 1; long overflows beyond 20!).
 * 3. Reverse a positive integer. 4. Check prime (n < 2 is not prime).
 * 5. Print multiplication table. 6. Print inverted triangle.
 * Predict: for(int i=0;i<5;i+=2) prints i -> 0 2 4.
 */
