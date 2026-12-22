/* 3D ARRAY
 * int[][][] cube = new int[2][2][3]; two layers, two rows, three columns.
 * Access cube[layer][row][column]. Each dimension is an array of references
 * to the next dimension until primitive values. Jagged dimensions possible.
 * Traverse with 3 nested loops; O(layers * rows * cols) for rectangular shape.
 */
public class ThreeDimensionalArray {
    public static void main(String[] args) {
        int[][][] cube = {{{1,2,3},{4,5,6}},{{7,8,9},{10,11,12}}};
        for (int l = 0; l < cube.length; l++) {
            System.out.println("Layer " + l);
            for (int r = 0; r < cube[l].length; r++) {
                for (int c = 0; c < cube[l][r].length; c++) {
                    System.out.print(cube[l][r][c] + " ");
                }
                System.out.println();
            }
        }
        System.out.println(cube[1][0][2]); // 9
    }
}
/* Practice: sum all 12 values (78); find maximum (12); count layers (2).
 * Example use case: temperature data indexed by building, floor, and room.
 */
