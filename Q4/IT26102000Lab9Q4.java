import java.util.Scanner;

public class IT26102000Lab9Q4{
	
	public static void main(String[] args){
		
		String[] name = new String[5];
		double[] total = new double[5];
		char[] grade = new char[5];
		double assignment = 0;
		double exam = 0;
		
		Scanner input = new Scanner(System.in);
		
		for(int count = 0; count < 5; count++){
			
			System.out.print("Enter name of student " +(count+1)+ ": ");
			name[count] = input.nextLine();
			
			System.out.print("Enter assignment mark (out of 100) for " + name[count]+ ": ");
			assignment = input.nextDouble();
			
			System.out.print("Enter exam paper mark (out of 100) for " + name[count]+ ": ");
			exam = input.nextDouble();
			input.nextLine();
			
			System.out.println();
			
			total[count] = calcFinalMark(assignment,exam);
			grade[count] = findGrades(total[count]);
			
		}
		
		System.out.println("Name\t\tTotal\t\tGrade");
		
		for(int count = 0; count < 5; count++){
			
			printDetails(name[count],total[count],grade[count]);
		}
		
	}
	
	public static double calcFinalMark(double assignment,double exam){
		
		double total = 0;
		
		total = assignment * 0.3 + exam * 0.7;
		return total;
	}
	
	public static char findGrades(double total){
		
		char grade;
		
		if(total >= 75){
			
			grade = 'A';
			return grade;
		}
		
		else if(total >= 60){
			
			grade = 'B';
			return grade;
		}
		
		else if(total >= 50){
			
			grade = 'C';
			return grade;
		}
		
		else {
			
			grade = 'F';
			return grade;
		}
		
		
    }
	
	public static void printDetails(String name, double total, char grade){
		
		System.out.printf("%s\t\t%.2f\t\t%c%n",name,total,grade);
		
	}
}