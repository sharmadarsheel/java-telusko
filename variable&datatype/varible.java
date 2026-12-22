/*
 * 02 | Variables, literals aur primitive data types
 *
 * int num1 = 3; ko padho
 * int type hai, num1 variable ka naam, 3 literal (code mein likhi value).
 * Declaration naam aur type batata hai. Pehli value dena initialization hai.
 * Baad mein num1 = 8; reassignment hai. Dobara int likhoge toh same scope
 * mein duplicate declaration error aayega. Equality check ke liye == hai.
 *
 * Yahan sab local variables hain. Inhe read karne se pehle value deni hoti
 * hai. Fields ko default values milti hain, jaise int ko 0 aur boolean ko false.
 *
 * Java ke 8 primitive types
 * Whole numbers (signed)     byte 8 bits, short 16, int 32, long 64
 * Approximate decimals       float 32 bits, double 64 bits
 * UTF-16 code unit           char 16 bits, 0 se 65535
 * Logical value              boolean true ya false
 * String reference type hai. 'k' char hai, "k" String hai.
 */
public class varible {
    public static void main(String[] args) {
        // int ki range -2147483648 se 2147483647 tak hai.
        int num1 = 3;
        int num2 = 4;
        // Dono operands int hain. Pehle 3 + 4 evaluate hoga, phir 7 print hoga.
        // "Sum " + num1 + num2 gives "Sum 34" because + left se group hota hai.
        // "Sum " + (num1 + num2) gives "Sum 7".
        System.out.println(num1 + num2);

        // Decimal literal default double hai. f se literal float banta hai.
        // f hataoge toh double se float conversion ke liye compiler error aayega.
        float num4 = 9.22f;
        // byte ki range -128 se 127 hai. Constant 3 fit hota hai.
        // byte x = num1; fail hoga kyunki num1 non-final int variable hai.
        byte r = 3;
        // double, float se zyada precision deta hai. Dono mein rounding ho sakti hai.
        double d = 4.54534;
        // 98 int hai. Java ise long mein automatically widen kar sakta hai.
        // 3000000000L mein L zaroori hai kyunki 3000000000 int se bada hai.
        long l = 98;
        System.out.println(l);
        System.out.println(d);
        System.out.println(r);
        System.out.println(num4);

        // Single quotes mein ek UTF-16 code unit. Kuch emoji ko do units chahiye.
        char c = 'k';
        System.out.println(c);
        System.out.println();

        // Java mein 1 ya 0 directly boolean ko assign nahi kar sakte.
        boolean b = true;
        System.out.println(b);
    }
}

/*
 * Revision | Run karne se pehle predict karo
 * 1. num1 / num2 aur (double) num1 / num2 ke results?
 * 2. byte sum = r + 1; compile hoga?
 * 3. Missing primitive short use karke 32000 store karo. 33000 chalega?
 * 4. c + 1 aur "" + c + 1 print karne par kya milega?
 *
 * Answer key
 * 1. 0 aur 0.75. Integer division fractional part hata deti hai.
 *    (double) (num1 / num2) se 0.0 milega kyunki cast division ke baad hua.
 * 2. Nahi. Arithmetic mein r int mein promote hota hai. int sum = r + 1; works.
 * 3. short seats = 32000; valid hai. Range -32768 se 32767 hai.
 * 4. 108 aur k1. Numeric addition mein 'k' ki value 107 hai.
 *    Empty String se start karoge toh + concatenation karega.
 */
