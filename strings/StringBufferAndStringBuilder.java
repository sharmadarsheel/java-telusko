/* STRINGBUFFER AND STRINGBUILDER
 * Both represent mutable character sequences. StringBuilder generally suited
 * to single-threaded construction; StringBuffer has synchronized methods.
 * Synchronization per method does not make every multi-step operation atomic.
 * append, insert, delete, reverse, setCharAt modify content; toString returns String.
 * length = characters currently stored; capacity = available storage before growth.
 */
public class StringBufferAndStringBuilder {
    public static void main(String[] args) {
        StringBuilder builder = new StringBuilder("Java");
        builder.append(" Code");
        builder.insert(4, "- ");
        System.out.println(builder); // Java-  Code
        builder.delete(4, 6); // end index excluded
        builder.setCharAt(0, 'j');
        System.out.println(builder); // java Code
        System.out.println(builder.reverse()); // edoC avaj
        StringBuffer buffer = new StringBuffer("Hello");
        buffer.append(" World");
        System.out.println(buffer); // Hello World
        System.out.println(buffer.length()); // 11
        String result = buffer.toString();
        buffer.append("!");
        System.out.println(result); // Hello World (immutable String snapshot)
    }
}
/* Practice: reverse String without reverse(); build comma-separated numbers;
 * implement palindrome check. Compare String, StringBuffer, StringBuilder.
 * StringBuilder does not override equals for content: compare toString values.
 */
