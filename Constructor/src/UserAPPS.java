class User01{
	int id ;
	String name ;
	String email;
	
	public User01() {
		this(10);
	}
	
	public User01(int id) {
		this(20, "Arun");
		this.id= id;
		}
	
	public User01(int id ,String name) {
		this.id= id;
		this.name = name;
		this(30, "Arun" , "sanju@gmail.com");
		
		}
	
	public User01(int id ,String name, String email) {
		
		this.id= id;
		this.name = name;
		this.email = email;
		}
	
}
public class UserAPPS {
public static void main(String[] args) {
	static int a = 2;
	User01 user = new User01();
	System.out.println(user.id + " : "+ user.name+ " "+ user.email);
}
}
