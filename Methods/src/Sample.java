
public class Sample {
	
	public static void add() {
		int a = 10;
		int b = 20;
		int c = a+b;
		System.out.println("the sum of A and B is " + c);
	}
	
	public static void sub(int a, int b) {
		int c = b-a;
		System.out.println("the substraction of A and B is "+ c);
	}
	public static int mul() {
		int a = 10;
		int b = 20;
		int c = a*b;
		return c;
	}
	public static int div(int a , int b) {
		int c = b/a;
		return c;
	}
	public static int mod(int a, int b) {
		int c = b%a;
		return c;
	}
	
public static void main(String[] args) {
	Sample.add();
	
	Sample.sub(10,20);
	
	int mulResult = Sample.mul();
	System.out.println("The Product of A and B is "+ mulResult);
	
	int divResult = Sample.div(10,20);
	System.out.println("The Division of A and B is "+ divResult);
	
	int modResult = Sample.mod(10, 20);
	System.out.println("The Mod of A and B is "+ modResult);
	
}
}
