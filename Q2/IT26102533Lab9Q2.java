
import java.util.Scanner;

public class IT26102533Lab9Q2 {

    public static double circleArea(double radius) {

        double area;

        area = Math.PI * radius * radius;

        return area;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double radius, result;

        System.out.print("Enter the radius: ");
        radius = input.nextDouble();

        result = circleArea(radius);

        System.out.printf("Area of the circle: %.2f%n", result);

        input.close();
    }
}
