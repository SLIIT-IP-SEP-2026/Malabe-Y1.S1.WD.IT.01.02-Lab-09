import java.util.Scanner;

public class IT26102000Lab9Q1{
	
	public static void main(String[] args){
		
		double valueA, valueB, valueC, valueXPlus, valueXMinus, insideSquare;
		
		Scanner input = new Scanner(System.in);
		
		//getting the values from keyboard
		System.out.print("Enter value a: ");
		valueA = input.nextDouble();
		
		System.out.print("Enter value b: ");
		valueB = input.nextDouble();
		
		System.out.print("Enter value c: ");
		valueC = input.nextDouble();
		
		//calculations
		insideSquare = Math.pow(valueB,2)-4 * valueA * valueC;
		
		valueXMinus = (-(valueB) - Math.sqrt (insideSquare))/(2* valueA);
		valueXPlus = (-(valueB) + Math.sqrt(insideSquare))/(2* valueA);
		
		//checking whether roots are real and different
		if(insideSquare > 0){
			System.out.println("\nRoots are real and different: ");
			System.out.printf("Root 1: %.2f%n",valueXPlus);
			System.out.printf("Root 2: %.2f%n",valueXMinus);
		}
		
		
	}
}