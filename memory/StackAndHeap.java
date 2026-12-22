/* STACK AND HEAP MEMORY
 * JVM stack per thread hota hai. Each method call creates a stack frame with
 * local variables, operands and return information. Method returns -> frame removed.
 * Heap shared hota hai; objects and arrays logically allocated here, GC manages
 * unreachable objects. Actual JVM may optimize allocations (escape analysis).
 * Local primitive value and local reference normally frame mein; instance fields
 * object ke part hote hain. Reference variable and object are different.
 * Recursion can cause StackOverflowError; heap exhaustion can cause OutOfMemoryError.
 */
public class StackAndHeap {
    static class Box { int value; Box(int value) { this.value = value; } }
    static void change(Box b, int n) {
        b.value = 20; // copied reference points to same heap object
        n = 20; // local copy only
        b = new Box(99); // reassignment only changes local reference
    }
    public static void main(String[] args) {
        int n = 10;
        Box first = new Box(10);
        Box alias = first;
        change(first, n);
        System.out.println(n); // 10
        System.out.println(first.value); // 20
        System.out.println(alias.value); // 20
        first = null; // object still reachable through alias
        alias = null; // may now be eligible for GC (not immediately guaranteed)
    }
}
/* Visual model: main frame: first, alias -> Box(value=20) on heap.
 * change frame: copied b and n; frame disappears on return.
 * Practice: draw stack/heap before, during and after change().
 */
