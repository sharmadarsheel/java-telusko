/* METHOD OVERLOADING | Compile-time polymorphism
 * Same method name, different parameter lists (number/type/order).
 * Return type alone cannot distinguish overloads. Parameter names don't matter.
 * Compiler selects overload using compile-time argument types and conversions.
 * Exact match generally preferred over widening, boxing and varargs.
 */
public class MethodOverloading {
    static int add(int a, int b) { return a + b; }
    static int add(int a, int b, int c) { return a + b + c; }
    static double add(double a, double b) { return a + b; }
    public static void main(String[] args) {
        System.out.println(add(2, 3)); // 5
        System.out.println(add(2, 3, 4)); // 9
        System.out.println(add(2.5, 3.5)); // 6.0
        System.out.println(add(2, 3.5)); // 5.5 (int widens to double)
    }
}
/* Practice: overload area for square, rectangle and circle.
 * int f(int x) and double f(int x) together? No.
 * Ambiguity: f(int,double) and f(double,int) called with (1,1).
 */
