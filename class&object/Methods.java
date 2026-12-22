/* METHODS IN JAVA
 * Method reusable named code block hai; type, name, parameter list and body.
 * Syntax: access-modifier static(optional) returnType methodName(parameters) { ... }
 * void returns no value; non-void method must return compatible value on normal paths.
 * Parameters declaration mein; arguments actual call mein. Java pass-by-value hai.
 * Instance methods object se, static methods class se call karo.
 * Method local variables scope only within that method/block.
 */
public class Methods {
    static int square(int number) { return number * number; }
    static void greet(String name) { System.out.println("Hello " + name); }
    static void update(int value) { value = 100; }
    static void updateArray(int[] values) { values[0] = 100; }
    int multiply(int a, int b) { return a * b; }
    public static void main(String[] args) {
        greet("Java");
        System.out.println(square(5)); // 25
        Methods demo = new Methods();
        System.out.println(demo.multiply(3, 4)); // 12
        int n = 5;
        update(n);
        System.out.println(n); // 5 (primitive copied)
        int[] arr = {5};
        updateArray(arr);
        System.out.println(arr[0]); // 100 (copied reference, same array)
    }
}
/* Practice: isEven(int), factorial(int), max(int,int), printTable(int).
 * Can static main directly use instance multiply without an object? No.
 * Returning a value and printing it are different operations.
 */
