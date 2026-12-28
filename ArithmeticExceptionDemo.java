import java.util.*;

public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int a=sc.nextInt();
      int b=sc.nextInt();
      System.out.println(a/b);
    }
}

/*
=========================== RUNTIME OUTPUT (EXCEPTION) ==========================

Input:
10
0

Output:
Exception in thread "main" java.lang.ArithmeticException: / by zero
        at Main.main(Main.java:8)

==================================================================================

EXPLANATION:
- Integer division by zero is not allowed in Java.
- When b = 0, the expression a / b throws ArithmeticException.
- Since there is no try-catch block, the program terminates
  abnormally and the JVM prints the stack trace.
- Line 8 is the division statement: System.out.println(a/b);

Fix: handle with try-catch, or validate that b != 0 before dividing.
*/
