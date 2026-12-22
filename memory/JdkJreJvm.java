/* JDK, JRE AND JVM
 * JVM = Java Virtual Machine, loads/verifies/executes class bytecode.
 * JRE = runtime environment: JVM + runtime libraries/components.
 * JDK = development kit: runtime + tools e.g. javac, java, javadoc, jar.
 * Modern JDKs ship the runtime within the JDK; separate JRE packaging depends
 * on vendor/version. Java bytecode portable with compatible JVM.
 * Pipeline: .java -> javac -> .class bytecode -> JVM -> execution.
 * JVM interprets bytecode and may JIT compile hot code to native instructions.
 * Class loading, linking (verification/preparation/resolution), initialization.
 * javac JdkJreJvm.java then java JdkJreJvm; Java 11+ supports source-file mode.
 */
public class JdkJreJvm {
    public static void main(String[] args) {
        System.out.println("Java version: " + System.getProperty("java.version"));
        System.out.println("JVM: " + System.getProperty("java.vm.name"));
        System.out.println("OS: " + System.getProperty("os.name"));
    }
}
/* Practice: What is bytecode? Why is JVM platform-specific? Why is Java portable?
 * Answers: javac compiles; JVM targets OS/CPU; compatible class files run on
 * different JVMs; JIT compiles hot bytecode during execution.
 */
