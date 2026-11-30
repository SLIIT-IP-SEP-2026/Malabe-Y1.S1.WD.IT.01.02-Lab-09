import java.util.Scanner;
public class IT26102736Lab9Q2 {
	
    // Method to calculate circle area
    public static double circleArea(double radius) {
        double area = Math.PI * Math.pow(radius, 2);
        return area;
    }

    public static void main(String[] args) {
		
		//creaitng a scanner object
        Scanner input = new Scanner(System.in);
		
		//inputing radius
        System.out.print("Enter the radius: ");
        double radius = input.nextDouble();

		//calcualting area
        double result = circleArea(radius);
		
		//displaying area
        System.out.println("Area of the circle: " + result);

    }
}
