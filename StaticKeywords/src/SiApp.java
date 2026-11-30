import java.util.Scanner;

class BusinessMan{
	int p;
	int t;
	float r ;
	float si;
	public void acceptInput() {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter P");
		p = sc.nextInt();
		System.out.println("enter t");
		t = sc.nextInt();
		r= 2.0f;
	}
	public void computerSI() {
		si = (p*t*r)/100;
	}
	public void displaySI() {
		System.out.println("Si is "+ si);
	}
	
}

public class SiApp {
public static void main(String[] args) {
	BusinessMan malya = new BusinessMan();
	BusinessMan modi = new BusinessMan();
	BusinessMan adani = new BusinessMan();
	
	malya.acceptInput();
	malya.computerSI();
	malya.displaySI();
	
	modi.acceptInput();
	modi.computerSI();
	modi.displaySI();
	
	adani.acceptInput();
	adani.computerSI();
	adani.displaySI();
	
	
}
}
