package controlconstructs;
import java.util.*;
public class DivOf5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n = sc.nextInt();
		
		if(n%5==0 && n%10 == 0) {
			System.out.println("Success");
		}
		else {
			System.out.println("Failure");
		}
	}
}
