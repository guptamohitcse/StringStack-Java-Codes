
public class MethodUse {
	public static int add(int a, int b) {
		return a+b;
	}
	public static int sub(int a, int b) {
		return a-b;
	}
	public static int mul(int a, int b) {
		return a*b;
	}
	public static int div(int a, int b) {
		return a/b;
	}
public static void main(String[] args) {
	System.out.println("the sum is "+ MethodUse.add(10,20));
	System.out.println("the substraction is "+ MethodUse.sub(20,10));
	System.out.println("the multiplication is "+ MethodUse.mul(10,20));
	System.out.println("the division is "+ MethodUse.div(20,10));
	
	System.out.println("the average is "+ MethodUse.div(MethodUse.add(20,10), 2));
}
}
