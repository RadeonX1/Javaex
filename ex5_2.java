import java.util.Scanner;
public class ex5_2 {
        public static String calculateGrade(int score) {
        if (score < 0 || score > 100) {
            return "Invalid score";
        } else if (score >= 80) {
            return "A";
        } else if (score >= 70) {
            return "B";
        } else if (score >= 60) {
            return "C";
        } else if (score >= 50) {
            return "D";
        } else {
            return "F";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter score: ");
        int score = sc.nextInt();

        System.out.println("Grade = " + calculateGrade(score));

        sc.close();
    }
}
