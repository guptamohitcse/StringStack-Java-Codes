package assignment;

public class Product {

	int id;
	String name;
	String desc;
	int stock;
	int price;
	
	public void sell() {
		System.out.println(name + " product is selling");
	}
	public void buy() {
		System.out.println(name + " product is buying");
	}
}
