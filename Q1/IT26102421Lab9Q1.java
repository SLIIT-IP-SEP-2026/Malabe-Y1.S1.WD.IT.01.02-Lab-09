import java.util.Scanner;
public class IT26102421Lab9Q1{
	public static void main(String[] args){
		Scanner input=new Scanner(System.in);
		
		System.out.print("Enter value a: ");
		double a=input.nextDouble();
		
		System.out.print("Enter value b: ");
		double b=input.nextDouble();
		
		System.out.print("Enter value c: ");
		double c=input.nextDouble();
		
		double discriminant=Math.pow(b,2)-4*a*c;
		
			double root1=(-b+Math.sqrt(discriminant))/(2*a);
			double root2=(-b-Math.sqrt(discriminant))/(2*a);
	
			System.out.println("Root 1: "+ root1);
			System.out.println("Root 2: "+ root2);
        
	}
}
