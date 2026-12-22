/* JAGGED ARRAY
 * Java array of arrays allows rows with different lengths.
 * int[][] data = new int[3][]; outer array allocates three null row references.
 * Har row separately allocate kar sakte hain. Useful for uneven data.
 * Traverse with data[i].length, not data[0].length for all rows.
 */
public class JaggedArray {
    public static void main(String[] args) {
        int[][] data = new int[3][];
        data[0] = new int[]{1, 2};
        data[1] = new int[]{3, 4, 5};
        data[2] = new int[]{6};
        for (int[] row : data) {
            for (int value : row) System.out.print(value + " ");
            System.out.println();
        }
    }
}
/* Output: 1 2 / 3 4 5 / 6 (separate lines).
 * Unallocated row is null; check before accessing its length.
 * Practice: create triangular array with row i containing i+1 elements.
 */
