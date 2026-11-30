import java.util.Scanner;

class Product{
	private int id ;
	private String name ;
	private int price;
	private int stock;
	private String description;
	
	public Product(int id , String name , int price , int stock, String description) {
		this.id = id;
		this.name = name;
		this.price = price;
		this.stock = stock;
		this.description = description;
	}
	
	public int getId() {
		return this.id;
	}
	public String getName() {
		return this.name;
	}
	public int getPrice() {
		return this.price;
	}
	public int getStock() {
		return this.stock;
	}
	public String getDesc() {
		return this.description;
	}
	
	public void purchase() {
		System.out.println(name + " product is being pushchased. ");
	}
}

public class ProductApp {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the product data as id : name : pricr : stock : description");
	Product p1 = new Product(sc.nextInt(), sc.next(), sc.nextInt(), sc.nextInt(), sc.next());
	System.out.println(p1.getId() + " : "+ p1.getName() + " : "+ p1.getPrice() + " : "+ p1.getStock() + " : "+ p1.getDesc());
	
	p1.purchase();
}
}
