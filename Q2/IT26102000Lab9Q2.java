import java.util.Scanner;

public class IT26102000Lab9Q2{
	
	public static void main(String[] args){
		
	double area, radius;

	Scanner value = new Scanner(System.in);
	
	//getting radius value from keyboard
	System.out.print("Enter the radius of the circle: ");
	radius = value.nextDouble();
	
	//calling the method 
	area = circleArea(radius);
	
	System.out.println("The area of the circle with radius " +radius+ " is: " +area);
	
		
	}
	
	//method creation
	public static double circleArea(double radius){
		
		double area = Math.PI * radius * radius;
		
		//returning area
		return area;
		
	}
}