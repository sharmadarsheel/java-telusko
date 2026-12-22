/* MULTIDIMENSIONAL ARRAY
 * Java 2D array actually array of arrays hai. multi[row][col] element access.
 * int[][] matrix = new int[3][3]; allocates 3 rows of 3 ints each.
 * matrix.length = rows; matrix[i].length = row i ki column count.
 * Nested loop se row-wise traverse karo. r rows, c columns -> O(r*c).
 * Each row ek array object alag se exist karta hai; contiguous matrix guarantee nahi.
 */
public class MultiDimensionalArray {
    public static void main(String[] args) {
        int[][] multi = {{1,2,3},{4,5,6},{7,8,9}};
        for (int i = 0; i < multi.length; i++) {
            for (int j = 0; j < multi[i].length; j++) {
                System.out.print(multi[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println(multi[1][2]); // 6
    }
}
/* Output: 1 2 3 / 4 5 6 / 7 8 9 (separate rows), then 6.
 * Earlier loop class body mein tha; executable statements main/method mein rakho.
 * Printing multi directly gives identity-like text. Arrays.deepToString(multi) for contents.
 * Practice: print column-wise; sum each row; transpose matrix; diagonal sum.
 */
