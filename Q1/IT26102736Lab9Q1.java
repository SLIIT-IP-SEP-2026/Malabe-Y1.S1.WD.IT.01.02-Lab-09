import java.util.Scanner; 
public class IT26102736Lab9Q1{
	public static void main (String[] args) {
		
		//declare
		double x1 , x2 ;
		//creating a scanner object 
		Scanner input = new Scanner(System.in);
		
		//inputing 3 numbers
		System.out.print("Enter value 'a': ");//input value a
		double a = input.nextDouble();
		
		System.out.print("Enter value 'b': ");//input value b
		double b = input.nextDouble();
		
		System.out.print("Enter value 'c': ");//input value c
		double c = input.nextDouble();
		
		//discriminant
		double discriminant = ( Math.pow (b , 2) - 4*a*c);
		
		if (discriminant >0 ) {
			x1 = (-b + Math.sqrt(discriminant) / 2*a);
			x2 = (-b - Math.sqrt(discriminant) / 2*a);
			System.out.println("Roots are real and different");
			System.out.println("root 1: " +x1);
			System.out.println("root 2: "+x2);
			
		}
		else if (discriminant == 0){
			x1 = (-b + Math.sqrt(discriminant) / 2*a);
			x2 = (-b - Math.sqrt(discriminant) / 2*a);
			System.out.println("Roots are real and coincidence with each other");
			System.out.println("root 1: " +x1);
			System.out.println("root 2: "+x2);
		}
		else{
			System.out.println("Roots are not real. " ); 
		}
	}	
}