/* WHAT IS STRING?
 * String Java ki class hai jo immutable characters (UTF-16 code units) represent karti hai.
 * String literal e.g. "Java" is interned in the string pool. new String creates a separate object.
 * == compares object reference identity; equals() compares content.
 * length() returns UTF-16 units, charAt(index) accesses one unit, substring(start,end)
 * includes start and excludes end. String methods return values instead of mutating.
 */
public class StringBasics {
    public static void main(String[] args) {
        String s = "Java";
        String same = "Java";
        String fresh = new String("Java");
        System.out.println(s == same); // true (identical interned literal)
        System.out.println(s == fresh); // false
        System.out.println(s.equals(fresh)); // true
        System.out.println(s.length()); // 4
        System.out.println(s.charAt(1)); // a
        System.out.println(s.substring(1, 3)); // av
        System.out.println(s.toUpperCase()); // JAVA
        System.out.println(s.contains("av")); // true
        System.out.println(s + " Programming"); // Java Programming
    }
}
/* Practice: count vowels; reverse text; check palindrome; compare ignoring case.
 * Empty string "" differs from null. Index out of bounds throws exception.
 * s.equalsIgnoreCase("java") is true. Avoid == for content checks.
 */
