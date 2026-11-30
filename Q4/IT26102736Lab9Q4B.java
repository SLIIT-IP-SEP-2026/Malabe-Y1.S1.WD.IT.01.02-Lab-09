
public class IT26102736Lab9Q4B {
	
	//creating finalgrade method
    public static String findGrades(double mark) {
        if (mark >= 75) {
            return "A";
        }
        else if (mark >= 60) {
            return "B";
        }
        else if (mark >= 50) {
            return "C";
        }
        else {
            return "F";
        }
    }

    public static void main(String[] args) {

        String grade = findGrades(74.70);

        System.out.println("Grade: " + grade);
    }
}


