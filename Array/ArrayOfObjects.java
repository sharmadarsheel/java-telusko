/* ARRAY OF OBJECTS
 * Student[] students = new Student[3]; creates an array with 3 null references.
 * Student objects separately new se create karne hote hain.
 * Each element stores a reference, not a copy of object. Access fields with dot.
 */
public class ArrayOfObjects {
    static class Student {
        String name; int marks;
        Student(String name, int marks) { this.name = name; this.marks = marks; }
    }
    public static void main(String[] args) {
        Student[] students = new Student[3];
        students[0] = new Student("Aman", 85);
        students[1] = new Student("Riya", 92);
        students[2] = new Student("Neha", 78);
        for (Student student : students) {
            System.out.println(student.name + ": " + student.marks);
        }
        Student alias = students[0];
        alias.marks = 90;
        System.out.println(students[0].marks); // 90
    }
}
/* Practice: find highest marks, average marks, search by name.
 * new Student[3] alone creates no Student instance; uninitialized entry is null.
 */
