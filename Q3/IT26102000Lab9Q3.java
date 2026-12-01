public class IT26102000Lab9Q3{
	
	public static void main(String[] args){
		
	int toatalValue = 0;	
	
	//calculating and printing the sum of (3 ∗ 4 + 5 ∗ 7)^2
	toatalValue = square(add(multiply(3,4),multiply(5,7)));
	System.out.println("Result of (3 * 4 + 5 * 7)^2 : " + toatalValue);
	
	toatalValue = 0;
	
	//calculating and printing the sum of (4 + 7)^2 + (8 + 3)^2
	toatalValue = add(square(add(4,7)),square(add(8,3)));
	System.out.println("Result of (4 + 7)^2 + (8 + 3)^2 : " + toatalValue);
		
	}
	
	//creation of the methods
	public static int add(int num1,int num2){
		
		int sum = num1 + num2;
		return sum;
	}
	public static int multiply(int num1,int num2){
		
		int total = num1 * num2;
		return total;
	}
	public static int square(int num1){
		
		int sum = num1*num1;
		return sum;
	}
}