import java.util.Scanner;
class Employee {
int employeeId;
String employeeName;
double basicSalary;
Employee(int id, String name, double salary) {
this.employeeId = id;
this.employeeName = name;
this.basicSalary = salary;
}
void displayEmployee() {
System.out.println(employeeId + " " + employeeName);
}
}
class TransportEmployee extends Employee {
int distance;
TransportEmployee(int id, String name, double salary, int distance) {
super(id, name, salary);
this.distance = distance;}
double calculateAllowance() {
if (distance <= 10) {
 return basicSalary * 0.05;
} else if (distance <= 30) {
return basicSalary * 0.10;
} else {
return basicSalary * 0.15;
}
}
double calculateFinalSalary() {
return basicSalary + calculateAllowance();
}
void displaySalaryDetails() {
displayEmployee();
System.out.printf("%.2f%n",calculateAllowance());
System.out.printf("%.2f%n",calculateFinalSalary());
}
}
public class Main {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int id = sc.nextInt();
String name = sc.next();
double salary = sc.nextDouble();
int distance = sc.nextInt();
TransportEmployee emp = new TransportEmployee(id, name, salary, distance);
emp.displaySalaryDetails();
sc.close();
}
}