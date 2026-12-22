/*
 * 01 | Source code se output tak
 *
 * Tumne hello.java likhi. Phir hello.class kahan se aayi?
 * 1. javac hello.java  -> Compiler syntax aur types check karta hai.
 *    Successful compilation par hello.class mein JVM bytecode likhta hai.
 * 2. java hello        -> Launcher JVM start karta hai. JVM class load
 *    aur verify karti hai, phir main method se tumhara code chalta hai.
 *    JVM bytecode interpret kar sakti hai aur JIT frequently used code
 *    ko machine instructions mein compile kar sakta hai.
 *
 * JDK mein javac aur java jaise tools milte hain. Compatible JVM hone par
 * wahi bytecode alag operating systems par chal sakta hai.
 * Java 11+ mein 'java hello.java' bhi chalega. Is mode mein compilation
 * memory mein hoti hai, isliye nayi .class file disk par zaroori nahi.
 */

// Public class ka naam aur file ka naam case ke saath match karo.
// Convention Hello hota hai. Yahan original hello.java ka naam rakha hai.
public class hello {
    // public = bahar se accessible. static = hello ka object banana zaroori nahi.
    // void = koi value return nahi hoti. Printing aur returning alag actions hain.
    // String[] args command-line words rakhta hai. 'java hello Jaipur'
    // mein args[0] "Jaipur" hai. Bina arguments ke args.length zero hai.
    public static void main(String[] args ){
        // System ek class hai, out standard output stream hai.
        // println text print karke next line par le jaata hai.
        // Double quotes String ki boundary hain. Output mein quotes nahi aate.
        System.out.println("Hello world");
    }
}

/*
 * Output
 * Hello world
 *
 * Pehle predict karo, phir try karo
 * 1. 'java hello Jaipur' se output badlega?
 * 2. Do baar print("Hi") aur do baar println("Hi") mein kya farq hai?
 * 3. Source edit karke seedha 'java hello' chalaya. Purana output kyun?
 *
 * Check
 * 1. Nahi. Hum args ko print hi nahi kar rahe.
 * 2. print se HiHi ek line mein. println se har Hi alag line mein.
 * 3. Class mode mein purani hello.class chal rahi hai. Dobara javac chalao.
 */
