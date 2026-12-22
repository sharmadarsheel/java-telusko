/* DRAWBACKS OF ARRAY
 * Fixed length after creation; resizing needs another array and copy.
 * Insertion/deletion in middle often shifts elements O(n).
 * Array uses one declared element type (reference arrays allow compatible subtypes).
 * Linear search O(n) if unsorted; indexed access O(1). Memory waste if oversized.
 * ArrayList supports dynamic resizing, but uses boxed types for primitive values.
 */
import java.util.Arrays;
import java.util.ArrayList;
public class ArrayDrawbacks {
    public static void main(String[] args) {
        int[] fixed = {10, 20, 30};
        int[] bigger = Arrays.copyOf(fixed, 4);
        bigger[3] = 40;
        System.out.println(Arrays.toString(fixed)); // [10, 20, 30]
        System.out.println(Arrays.toString(bigger)); // [10, 20, 30, 40]
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10); list.add(30); list.add(1, 20);
        System.out.println(list); // [10, 20, 30]
    }
}
/* Practice: remove an element manually by shifting; explain why array length
 * cannot change. ArrayList resizing is internally array-based; middle insert
 * can still be O(n). Choose array for fixed-size indexed data.
 */
