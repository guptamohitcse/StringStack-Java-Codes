import java.util.*;

public class GCDinput {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the value of M");
	int m = sc.nextInt();
	System.out.println("Enter the value of N");
	int  n = sc.nextInt();
	
	while(n !=0) {
		int rem = m%n;
		m  =n;
		n = rem;
	}
	System.out.println(m);
	
	
}
}
