package assignment;
import java.util.Scanner;
public class FibonaciNumber {
	
     static void FindFib(int n ) {
    	 int fib1 = 0;
    	 int fib2 = 1;
         int next = 0;
//    	 System.out.print(fib1 + " ");
//    	 System.out.print(fib2 + " ");
    	 
    	 for(int i =3; i<=n; i++) {	 
    		 next = fib1+fib2;
    		fib1 = fib2;
    		fib2 = next;
//    		System.out.print(next+ " ");
    	 }
    	System.out.println(next); 
     }
     
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();
		if(n == 1) {
			System.out.println(0);
		}
		else if(n == 2) {
			System.out.println(  1);
		}
		else {
		  FindFib(n);
		}
	}
}
