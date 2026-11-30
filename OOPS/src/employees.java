import java.util.Scanner;

class employee{
	
	int id;
	String name;
	int age;
	int salary;
	
	public void eat() {
		System.out.println(name + " Employee is eating and he is " + age +" year old");
	}
	public void work() {
		System.out.println("employee is working");
	}
}

public class employees {
public static void main(String[] args) {
	employee e1 = new employee();
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the name of employee");
    e1.name = sc.nextLine();
    
	System.out.println("Enter the Age of employee");
    e1.age = sc.nextInt();
    
    System.out.println("Enter the id of employee");
    e1.id = sc.nextInt();
    
    System.out.println("Enter the salary of employee");
    e1.salary = sc.nextInt();
     
    e1.eat();
    e1.work();
    System.out.println("name : age : id : salary");
    System.out.println(e1.name + " : " + e1.age + " : " + e1.id + " : " + e1.salary);
	
}
}
