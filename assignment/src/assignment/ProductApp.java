package assignment;
import java.util.Scanner;

public class ProductApp {
public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	Product p1 = new Product();
	Product p2 = new Product();
	// For 1st Product Inputs
	
	System.out.println("Enter the 1st product id");
	p1.id = sc.nextInt();
	
	System.out.println("Enter the 1st product name");
	sc.nextLine();
	p1.name = sc.nextLine();
	
	System.out.println("Enter the 1st product Description");
	p1.desc = sc.nextLine();
	
	System.out.println("Enter the 1st product stock");
	p1.stock = sc.nextInt();
	
	System.out.println("Enter the 1st product price");
	p1.price = sc.nextInt();
	
	// For 2nd Product Inputs
	
	System.out.println("Enter the 2nd product id");
	p2.id = sc.nextInt();
	
	System.out.println("Enter the 2nd product name");
	sc.nextLine();
	p2.name = sc.nextLine();
	
	System.out.println("Enter the 2nd product Description");
	p2.desc = sc.nextLine();
	
	System.out.println("Enter the 2nd product stock");
	p2.stock = sc.nextInt();
	
	System.out.println("Enter the 2nd product price");
	p2.price = sc.nextInt();
	
	
	p1.sell();
	p1.buy();
	System.out.println("id : name : desc : stock : price");
	System.out.println(p1.id + " : " + p1.name + " : "+ p1.desc + " : " + p1.stock + " : "+ p1.price);
	
	System.out.println("======================================");
	p2.sell();
	p2.buy();
	System.out.println("id : name : desc : stock : price");
	System.out.println(p2.id + " : " + p2.name + " : "+ p2.desc + " : " + p2.stock + " : "+ p2.price);
	
	
}
}
