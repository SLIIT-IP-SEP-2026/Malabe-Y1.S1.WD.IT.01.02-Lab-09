import java.util.Scanner;

public class IT26102457Lab9Q4 {

    // a) Final mark = 30% of assignment mark + 70% of exam paper mark
    public static double calcFinalMark(double assignmentMark, double examMark) {
        return assignmentMark * 0.3 + examMark * 0.7;
    }

    // b) Returns the grade for the given final mark
    public static char findGrades(double finalMark) {
        if (finalMark >= 75) {
            return 'A';
        } else if (finalMark >= 60) {
            return 'B';
        } else if (finalMark >= 50) {
            return 'C';
        } else {
            return 'F';
        }
    }

    // c) Prints the Name, Final Mark and Grade of a student
    public static void printDetails(String name, double finalMark, char grade) {
        System.out.printf("%-16s%-15.2f%c%n", name, finalMark, grade);
    }

    // d) Main method
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int STUDENTS = 5;
        String[] names = new String[STUDENTS];
        double[] finalMarks = new double[STUDENTS];
        char[] grades = new char[STUDENTS];

        for (int i = 0; i < STUDENTS; i++) {
            System.out.println();
            System.out.print("Enter Name of Student " + (i + 1) + ": ");
            names[i] = input.nextLine();

            System.out.print("Enter Assignment Mark (out of 100) for " + names[i] + ": ");
            double assignmentMark = input.nextDouble();

            System.out.print("Enter Exam Paper Mark (out of 100) for " + names[i] + ": ");
            double examMark = input.nextDouble();
            input.nextLine(); // clear the leftover newline

            finalMarks[i] = calcFinalMark(assignmentMark, examMark);
            grades[i] = findGrades(finalMarks[i]);
        }

        System.out.println();
        System.out.printf("%-16s%-15s%s%n", "Name", "Final Mark", "Grade");
        for (int i = 0; i < STUDENTS; i++) {
            printDetails(names[i], finalMarks[i], grades[i]);
        }

        input.close();
    }
}
