public class IT26102421Lab9Q3{
	
	public static void main(String[] args){
		
		public static int add(int a,int b){
			return a+b;
		}	
		public static int multiply(int a,int b){
			return a*b;
		}
		public static int square(int n){
			return n*n;
		}
	
	int term1=multiply(3,4);
	int term2=multiply(5,7);
	int sum1=add(term1,term2);
	int result1=square(sum1);
	
	int square1=square(add(4,7));
	int square2=square(add(8,3));
	int result2=add(square1,square2);
	
	System.out.println("Result of square(3 * 4 + 5 * 7): " + result1);
	System.out.println("Result of square(4+7)+sqrt(8+3): " + result2);
	
	}
}