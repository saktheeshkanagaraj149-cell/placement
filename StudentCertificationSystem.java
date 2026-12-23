import java.util.Scanner;
class Student {
int registerNumber;
String studentName;
Student(int registerNumber, String studentName) {
this.registerNumber = registerNumber;
this.studentName = studentName;
}
void displayStudent() {
System.out.println(registerNumber + " " + studentName);
}
}
class AcademicRecord extends Student {
int mark1;
int mark2;
int mark3;
AcademicRecord(int registerNumber, String studentName, int mark1, int mark2, int mark3) {
super(registerNumber, studentName);
this.mark1 = mark1;
this.mark2 = mark2;
this.mark3 = mark3;
}
int calculateTotal() {
return mark1 + mark2 + mark3;
}
double calculateAverage() {
return calculateTotal() / 3.0;
}
}
class Certification extends AcademicRecord {
Certification(int registerNumber, String studentName, int mark1, int mark2, int mark3) {
super(registerNumber, studentName, mark1, mark2, mark3);
}
String determineCertificate() {
if (mark1 < 40 || mark2 < 40 || mark3 < 40) {
return "Not Eligible";
}
double avg = calculateAverage();
if (avg >= 85) {
return "Gold";
} else if (avg >= 70) {
return "Silver";
} else if (avg >= 50) {
return "Bronze";
} else {
 return "Not Eligible";
}
}
void displayResult() {
displayStudent();
System.out.println(calculateTotal());
System.out.printf("%.2f%n", calculateAverage());
System.out.println(determineCertificate());
}
}
public class Main {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int regNo = sc.nextInt();
sc.nextLine();
String name = sc.nextLine();
int m1 = sc.nextInt();
int m2 = sc.nextInt();
int m3 = sc.nextInt();
Certification student = new Certification(regNo, name, m1, m2, m3);
student.displayResult();
sc.close();
}
}