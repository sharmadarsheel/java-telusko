/* OPERATORS | Java revision
 * Operator kisi operand (value/variable) par operation karta hai.
 * Arithmetic: + - * / %; integer division truncates toward zero.
 * Relational: == != < > <= >=; result boolean hota hai.
 * Logical: && || !; && and || short-circuit karte hain.
 * Assignment: = += -= *= /= %= &= |= ^= <<= >>= >>>=
 * Unary: + - ++ -- ! ~; prefix pehle update, postfix purani value deta hai.
 * Bitwise: & | ^ ~; bits par AND, OR, XOR, complement.
 * Shift: << left, >> signed right, >>> zero-fill right.
 * Ternary: condition ? valueIfTrue : valueIfFalse.
 * instanceof reference ka runtime type check karta hai; null -> false.
 * Precedence (high to low): postfix, unary, multiplicative, additive,
 * shift, relational/instanceof, equality, &, ^, |, &&, ||, ?:, assignment.
 * Parentheses clarity ke liye use karo. Assignment and ternary associate right.
 * Operands normally left-to-right evaluate hote hain; precedence grouping hai.
 */
public class Operators {
    public static void main(String[] args) {
        int a = 10, b = 3;
        System.out.println(a + b); // 13
        System.out.println(a - b); // 7
        System.out.println(a * b); // 30
        System.out.println(a / b); // 3, not 3.33
        System.out.println(a % b); // 1, remainder
        System.out.println((double) a / b); // 3.333...
        System.out.println(a > b); // true
        System.out.println(a == b); // false; = assignment hai
        System.out.println(a != b && b > 0); // true
        System.out.println(a < b || b > 0); // true
        System.out.println(!(a == b)); // true
        int zero = 0;
        System.out.println(zero != 0 && a / zero > 1); // false, division skipped
        int x = 5;
        System.out.println(x++); // 5; x becomes 6
        System.out.println(++x); // 7
        System.out.println(x--); // 7; x becomes 6
        System.out.println(--x); // 5
        x += 2; // x = 7
        x *= 3; // x = 21
        byte small = 10;
        small += 2; // implicit narrowing; small = small + 2 would not compile
        System.out.println(small); // 12
        int p = 5, q = 3; // binary 0101 and 0011
        System.out.println(p & q); // 1
        System.out.println(p | q); // 7
        System.out.println(p ^ q); // 6
        System.out.println(~p); // -6 (two's complement)
        System.out.println(p << 1); // 10
        System.out.println(p >> 1); // 2
        System.out.println(-8 >> 1); // -4
        System.out.println(-8 >>> 1); // 2147483644
        int max = a > b ? a : b;
        System.out.println(max); // 10
        Object value = "Java";
        System.out.println(value instanceof String); // true
        System.out.println(2 + 3 * 4); // 14
        System.out.println((2 + 3) * 4); // 20
        System.out.println("Java" + a + b); // Java103
        System.out.println(a + b + "Java"); // 13Java
        System.out.println(Integer.MAX_VALUE + 1); // wraps to Integer.MIN_VALUE
    }
}
/* Common mistakes:
 * int / 0 throws ArithmeticException; floating-point / 0 can yield Infinity or NaN.
 * % is remainder: -10 % 3 = -1. Integer overflow normally wraps silently.
 * == compares reference identity for objects; String content ke liye equals().
 * & and | on booleans evaluate both operands, unlike && and ||.
 * byte/short/char arithmetic usually promotes to int. int shift distance uses low 5 bits.
 * Practice: 1. Predict 7/2, 7%2, 7/2.0. 2. Predict 4<<2 and 4^3.
 * 3. Write even/odd using % and ternary. 4. Find largest of three using ternary.
 * Check: 1. 3, 1, 3.5. 2. 16, 7. Try 3 and 4 yourself.
 */
