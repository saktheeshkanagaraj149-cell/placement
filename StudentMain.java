import studentpackage.Student;

public class StudentMain {
    public static void main(String[] args) {
        // Create Student objects using constructor
        Student s1 = new Student(1, "Rahul", 85.5);
        Student s2 = new Student(2, "Priya", 45.0);

        // Use methods of the package class
        s1.display();
        s2.display();
    }
}
