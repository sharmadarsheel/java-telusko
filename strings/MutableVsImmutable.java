/* MUTABLE VS IMMUTABLE STRING
 * Immutable means object's content cannot change after creation.
 * String immutable hai. concat, replace, uppercase etc return a result;
 * original reference automatically update nahi hota. Reassignment allowed.
 * StringBuilder mutable sequence hai. append changes the same builder.
 * final reference cannot reassign, but a mutable object's state may change.
 * Strng ek cass hia isliye woh capital S se start hoti hai 
 */
public class MutableVsImmutable {
    public static void main(String[] args) {
        String original = "Java";
        String alias = original;
        original.concat(" World"); // returned value ignored
        System.out.println(original); // Java
        original = original.concat(" World");
        System.out.println(original); // Java World
        System.out.println(alias); // Java
        StringBuilder builder = new StringBuilder("Java");
        StringBuilder other = builder;
        builder.append(" World");
        System.out.println(other); // Java World
        final StringBuilder fixed = new StringBuilder("Hi");
        fixed.append("!"); // valid: same reference, changed content
        System.out.println(fixed); // Hi!
    }
}
/* Immutability enables safe sharing, stable hash codes, string pool reuse.
 * Practice: predict original/alias after replace(), substring() and reassignment.
 * Repeated string concatenation inside big loops may create intermediates.
 */
