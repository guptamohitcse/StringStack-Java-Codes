package assignment;

import java.util.Scanner;

public class PositiveNegative {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	 System.out.println("enter the Number");
	 int n = sc.nextInt();
	 
	 if(n>=0) {
		 System.out.println(n + " is Positive");
	 }
	 else {
		 System.out.println(n+ " is Negative");
	 }	 
}
}
