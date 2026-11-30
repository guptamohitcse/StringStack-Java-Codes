
public class GCD {
	
	static void findGCD(int a , int b) {
		while(b!=0) {
			int originalValueofB = b;
			b = (a%b);
			a = originalValueofB;
		}
		System.out.println(a);
	}
	
public static void main(String[] args) {
		findGCD(8,16);
	
	
	
	
	
	
	
	}

}
