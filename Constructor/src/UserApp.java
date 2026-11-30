import java.util.Scanner;

class User{
	int id;
	String name;
	String email;
	
	public User() {
		this(01,"Ansh","Ansh@gmail.com");
	}
	
public User(int id) {
		this.id = id;
	}

public User(int id , String name) {
	this.id = id;
	this.name = name;
}

public User(int id , String name, String email) {
	this.id = id;
	this.name = name;
	this.email = email;
}

public void register() {
	System.out.println(name + " user is registering with email "+ email );
}

public void login() {
	System.out.println(name + " User has logged in with email " + email);
}
}


public class UserApp {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		User u1 = new User();
		User u2 = new User(12);
		User u3 = new User(12,"Ramesh");
		User u4 = new User(12, "Mahesh", "mahesh@gmail.com");
		
		   u1.register();
		   u2.register();
		   u3.register();
		   u4.register();
		   
		
	}
}
