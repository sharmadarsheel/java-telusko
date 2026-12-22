/* CLASS AND OBJECT THEORY
 * Class ek user-defined type/blueprint hai: state (fields) + behaviour (methods).
 * Object concrete instance hai; har object ke instance fields independent hote hain.
 * Reference variable object ka reference rakhta hai, object itself nahi.
 * Constructor new ke waqt initial state set karta hai; no return type.
 * static members class se associated hote hain; instance members object se.
 * Encapsulation private data and controlled methods se achieve hoti hai.
 */
public class ClassAndObject {
    static class Student {
        String name;
        int marks;
        static int count;
        Student(String name, int marks) {
            this.name = name; // this current object ko refer karta hai
            this.marks = marks;
            count++;
        }
        void describe() { System.out.println(name + " " + marks); }
    }
    public static void main(String[] args) {
        Student first = new Student("Aman", 90);
        Student second = new Student("Riya", 80);
        first.describe(); // Aman 90
        second.describe(); // Riya 80
        Student alias = first; // new object nahi banta
        alias.marks = 95;
        first.describe(); // Aman 95
        System.out.println(Student.count); // 2
    }
}
/* Practice: create a Car class with speed and model; create two independent cars.
 * Predict: first == alias -> true; first == second -> false.
 * A null reference cannot call an instance method (NullPointerException).
 */
