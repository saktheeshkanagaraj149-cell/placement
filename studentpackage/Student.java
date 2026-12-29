package studentpackage;

public class Student {
    int rollNo;
    String name;
    double avg;

    // Constructor
    public Student(int rollNo, String name, double avg) {
        this.rollNo = rollNo;
        this.name = name;
        this.avg = avg;
    }

    // Method 1: display student details
    public void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name:    " + name);
        System.out.println("Average: " + avg);
        System.out.println("Result:  " + getResult());
        System.out.println("------------------------");
    }

    // Method 2: check pass or fail
    public String getResult() {
        if (avg >= 50) {
            return "Pass";
        } else {
            return "Fail";
        }
    }
}
