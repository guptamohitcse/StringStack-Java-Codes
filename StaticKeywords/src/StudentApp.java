class student{
	static String college;
	int id;
	String name;
	
	static {
		System.out.println("inside static block");
		college = "ssit";
	}
	
	{
		System.out.println("inside instance block");
		name = "rama";
	}
	
	public student(int id , String name) {
		this.id = id;
		this.name = name;
	}
	
	public static void sayHello() {
		System.out.println("hello");
	}
}


public class StudentApp {
	
public static void main(String[] args) {
	System.out.println("inside Main"); 
	student.sayHello();
	student s = new student(12, "ramesh");
	System.out.println("asta pista");	
}
static {
System.out.println("Begin");
}
}
