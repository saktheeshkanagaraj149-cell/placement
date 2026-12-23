import java.util.Scanner;

class Candidate {
    String candidateName;
    double finalScore;
    Candidate(String candidateName, double finalScore) {
        this.candidateName = candidateName;
        this.finalScore = finalScore;
    }
}
class RecruitmentEvaluator {
    double evaluate(int technical) {
        return technical;
    }
    double evaluate(int technical, int communication) {
        return (technical * 0.70) + (communication * 0.30);
    }
    double evaluate(int technical, int communication, int practical) {
        return (technical * 0.50)
                + (communication * 0.20)
                + (practical * 0.30);
    }
    double evaluate(Candidate[] candidates) {
        double total = 0;
        for (int i = 0; i < candidates.length; i++) {
            total += candidates[i].finalScore;
        }
        return total / candidates.length;
    }
    String determineStatus(double score) {
        if (score >= 85) {
            return "Excellent";
        }
        else if (score >= 70) {
            return "Selected";
        }
        else if (score >= 50) {
            return "Waiting List";
        }
        else {
            return "Rejected";
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        RecruitmentEvaluator obj = new RecruitmentEvaluator();
        double score = 0;
        if (t == 1) {
            int technical = sc.nextInt();
            score = obj.evaluate(technical);
        }
        else if (t == 2) {
            int technical = sc.nextInt();
            int communication = sc.nextInt();
            score = obj.evaluate(technical, communication);
        }
        else if (t == 3) {
            int technical = sc.nextInt();
            int communication = sc.nextInt();
            int practical = sc.nextInt();
            score = obj.evaluate(technical, communication, practical);
        }
        else if (t == 4) {
            int n = sc.nextInt();
            Candidate[] candidates = new Candidate[n];
            for (int i = 0; i < n; i++) {
                String name = sc.next();
                double marks = sc.nextDouble();
                candidates[i] = new Candidate(name, marks);
            }
            score = obj.evaluate(candidates);
        }
        System.out.printf("%.2f%n", score);
        System.out.println(obj.determineStatus(score));
        sc.close();
    }
}