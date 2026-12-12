import java.util.Scanner;

public class Task3_GradeCalculator {

    // converts marks to grade points (SMU grading table)
    static int gradePoint(double marks) {
        if (marks >= 90) return 10;
        else if (marks >= 80) return 9;
        else if (marks >= 70) return 8;
        else if (marks >= 60) return 7;
        else if (marks >= 50) return 6;
        else if (marks >= 40) return 5;
        else return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of subjects: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Enter at least 1 subject");
            return;
        }

        double[] marks = new double[n];
        double markSum = 0;
        double weighted = 0;
        double totalCredits = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Credits of subject " + (i + 1) + ": ");
            double credits = sc.nextDouble();
            System.out.print("Marks of subject " + (i + 1) + ": ");
            marks[i] = sc.nextDouble();

            markSum = markSum + marks[i];
            int gp = gradePoint(marks[i]);
            weighted = weighted + credits * gp;
            totalCredits = totalCredits + credits;
        }

        if (totalCredits == 0) {
            System.out.println("Total credits cannot be 0");
            return;
        }

        System.out.printf("Average marks: %.2f%n", markSum / n);
        System.out.printf("SGPA: %.2f%n", weighted / totalCredits);
    }
}
