/* ENHANCED FOR LOOP (FOR-EACH)
 * Syntax: for (Type variable : arrayOrIterable) { ... }
 * Direct elements milte hain; no manual index. Great for read-only traversal.
 * Cannot directly get index or traverse backwards; use traditional for as needed.
 * Assigning to loop variable does not replace the array element.
 * For objects, copied reference can still modify the referenced object.
 */
import java.util.Arrays;
public class EnhancedForLoop {
    public static void main(String[] args) {
        int[] numbers = {2, 4, 6};
        int sum = 0;
        for (int n : numbers) sum += n;
        System.out.println(sum); // 12
        for (int n : numbers) n *= 2; // copies only
        System.out.println(Arrays.toString(numbers)); // [2, 4, 6]
        for (int i = 0; i < numbers.length; i++) numbers[i] *= 2;
        System.out.println(Arrays.toString(numbers)); // [4, 8, 12]
    }
}
/* Practice: count even numbers; find largest; print reverse with normal loop.
 * Break and continue work in enhanced for. It cannot directly change indices.
 */
