/* NEED AND CREATION OF AN ARRAY
 * Array same element type ke values ka fixed-length indexed collection hai.
 * 100 marks ke liye 100 variables ki jagah int[] marks use karte hain.
 * Declaration: int[] a; allocation: a = new int[8]; initialization: {1,2,3}.
 * int a[] bhi valid hai; int[] a preferred syntax hai.
 * Index 0 se length-1 tak. Access/update by index normally O(1).
 * new int[9] has 9 zeros initially. boolean defaults false, references null.
 * Array ek object hai; variable stores reference. length is a field, no ().
 */
public class ArrayBasics {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6, 7, 5};
        for (int n = 0; n < a.length; n++) {
            System.out.println(a[n]);
        }
        int[] b = new int[9];
        b[1] = 10;
        b[2] = 20;
        b[0] = 30;
        for (int n = 0; n < b.length; n++) {
            System.out.println(b[n]); // 30, 10, 20, then six zeros
        }
    }
}
/* Common mistakes: a[a.length] throws ArrayIndexOutOfBoundsException.
 * Negative length throws NegativeArraySizeException; length zero is legal.
 * int[] x = null; x.length throws NullPointerException.
 * Practice: find sum, max, minimum, frequency of 5, reverse an array.
 * Predict: int[] x = new int[3]; System.out.println(x[2]); -> 0.
 * Multidimensional example is now in MultiDimensionalArray.java.
 */
