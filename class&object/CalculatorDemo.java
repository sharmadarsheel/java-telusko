/* CLASS AND OBJECT PRACTICAL | Calculator
 * Class ek blueprint hai; object us class ka instance hai.
 * new Calci() heap par object create karta hai aur reference return karta hai.
 * Instance method ko object reference se call karte hain.
 * public = accessible, int = return type, a/b = parameters.
 * Actual values passed during calls are arguments. return caller ko value deta hai.
 * Java arguments always pass by value (object references are copied too).
 */
class Calci {
    public int add(int a, int b) { return a + b; }
    public int sub(int d, int e) { return d - e; }
    public int mul(int a, int b) { return a * b; }
    public int divide(int a, int b) { return a / b; }
}

public class CalculatorDemo {
    // Standard entry point works with older Java versions too.
    public static void main(String[] args) {
        Calci c = new Calci(); // object creation + reference variable
        int addition = c.add(3, 4);
        int subtraction = c.sub(4, 5);
        int multiplication = c.mul(5, 2);
        int divide = c.divide(10, 2);
        System.out.println(addition); // 7
        System.out.println(subtraction); // -1
        System.out.println(multiplication); // 10
        System.out.println(divide); // 5
    }
}
/* Revision:
 * int division truncates. divide(7, 2) = 3, divide(7, 0) throws ArithmeticException.
 * A public class name must match its filename. Calci is package-private.
 * Practice: add a remainder method; create another Calci object; add a double division method.
 */
