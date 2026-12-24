import java.util.Scanner;

interface Academic {
    void setAcademicMarks(int m1, int m2);
    int getAcademicTotal();
}

interface Sports {
    void setSportsScore(int score);
    int getSportsScore();
}

class Student implements Academic, Sports {
    String name;
    int mark1, mark2;
    int sportsScore;

    Student(String name) {
        this.name = name;
    }

    @Override
    public void setAcademicMarks(int m1, int m2) {
        this.mark1 = m1;
        this.mark2 = m2;
    }

    @Override
    public int getAcademicTotal() {
        return mark1 + mark2;
    }

    @Override
    public void setSportsScore(int score) {
        this.sportsScore = score;
    }

    @Override
    public int getSportsScore() {
        return sportsScore;
    }

    void displayResult() {
        int total = getAcademicTotal() + getSportsScore();
        System.out.println("\n--- Student Report ---");
        System.out.println("Name           : " + name);
        System.out.println("Academic Total : " + getAcademicTotal());
        System.out.println("Sports Score   : " + getSportsScore());
        System.out.println("Overall Total  : " + total);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Mark 1 and Mark 2: ");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        System.out.print("Enter Sports Score: ");
        int sports = sc.nextInt();

        Student s = new Student(name);
        s.setAcademicMarks(m1, m2);
        s.setSportsScore(sports);
        s.displayResult();
        sc.close();
    }
}
