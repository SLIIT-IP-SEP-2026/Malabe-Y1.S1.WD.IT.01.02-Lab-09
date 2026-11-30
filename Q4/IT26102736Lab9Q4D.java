
import java.util.Scanner;
public class IT26102736Lab9Q4D {

    public static void main(String[] args) {
		
		//Creating a Scanner object
        Scanner input = new Scanner(System.in);
		
		//Decalring variables
		String name;
        double assignment, exam, finalMark;
        String grade;
		
		//creating arrays
        String[] names = new String[5];
        double[] marks = new double[5];
        String[] grades = new String[5];
		
		//looping for 5 students and storing the marks in arrays
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter Name of Student " + (i + 1) + ": ");
            name = input.next();

            // Get valid Assignment Mark
            do {
                System.out.print("Enter Assignment Mark (out of 100) for " + name + ": ");
                assignment = input.nextDouble();

                if (assignment < 0 || assignment > 100) {
                    System.out.println("Invalid number! Please enter a mark between 0 and 100.");
                }

            } while (assignment < 0 || assignment > 100);

            // Get valid Exam Paper Mark
            do {
                System.out.print("Enter Exam Paper Mark (out of 100) for " + name + ": ");
                exam = input.nextDouble();

                if (exam < 0 || exam > 100) {
                    System.out.println("Invalid number! Please enter a mark between 0 and 100.");
                }

            } while (exam < 0 || exam > 100);

            // Calculate Final Mark
            finalMark = (assignment * 0.30) + (exam * 0.70);

            // Find Grade
            if (finalMark >= 75) {
                grade = "A";
            }
            else if (finalMark >= 60) {
                grade = "B";
            }
            else if (finalMark >= 50) {
                grade = "C";
            }
            else {
                grade = "F";
            }

            // Store student details
            names[i] = name;
            marks[i] = finalMark;
            grades[i] = grade;

            System.out.println();
        }

        // Display results
        System.out.println("Name\t\tFinal Mark\tGrade");

        for (int i = 0; i < 5; i++) {

            System.out.println(names[i] + "\t\t" +
                    String.format("%.2f", marks[i]) + "\t\t" +
                    grades[i]);
        }

      
    }
}





