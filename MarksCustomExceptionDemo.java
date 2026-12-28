import java.util.*;

class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int mark1 = sc.nextInt();
    int mark2 = sc.nextInt();
    int mark3 = sc.nextInt();

    try {
      if (mark1 > 100 || mark2 > 100 || mark3 > 100) {
        throw new Add_Excep();
      }
      int total = mark1 + mark2 + mark3;
      System.out.println("Total: " + total);
    } catch (Add_Excep e) {
      System.out.println("Exception occurred: A subject mark is 100 or above.");
    }
  }
}

class Add_Excep extends Exception {
}
