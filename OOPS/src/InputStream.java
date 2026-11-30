import java.util.Scanner;
public class InputStream {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the Integer value");
	int a = sc.nextInt();
	System.out.println("the value of A int is " + a);
	
	System.out.println("Enter the Float value");
	float b = sc.nextFloat();
	System.out.println("the value of B float is " + b);
	
	System.out.println("Enter the Double value");
	double c = sc.nextDouble();
	System.out.println("the value of C double is " + c);
	
	System.out.println("Enter the boolean value");
	boolean d = sc.nextBoolean();
	System.out.println("the value of D  boolean is " + d);
	
	System.out.println("Enter the next() value");
	String e = sc.next();
	System.out.println("the value of E String is " + e);
	
	System.out.println("Enter the String nextLine() value");
	String f = sc.nextLine();
	System.out.println("the value of f string is " + f);
	
	System.out.println("Enter the character value");
	char g = sc.next().charAt(0);
	System.out.println("the value of character is " + g);
}
}
