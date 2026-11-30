package assignment;
import java.util.Scanner;
//GD
public class ArithmeticQuestion {
	
public static void arithmeticProgression(int a ,int d , int n) {
	for(int i =1; i<=n; i++) {
		System.out.print(a+" ");
		a= a+d;
}
}

public static void geometricProgression(int a , int r , int n) {
	 for(int i =0; i<=n; i++) {
//		 int originalA = a;
		 System.out.print(a * r+ " ");
		 r = (int)Math.pow(a, i);
//		 a = originalA*r;
	 }
	
}


public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the value of A ");
	int a = sc.nextInt();
	System.out.println("Enter the value of D ");
	int d = sc.nextInt();
	System.out.println("Enter the value of N ");
	int n = sc.nextInt();
	System.out.println("Enter the value of R ");
	int r = sc.nextInt();
	
//	arithmeticProgression(a,d,n);
	
	geometricProgression(a,r,n);
}
}
