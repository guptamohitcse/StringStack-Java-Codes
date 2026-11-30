	class Students{
		int age;
		String name;
		boolean pass;
		float marks;
		
		public void study() {
			System.out.println(name + " is the student is studing" + age + pass + marks + " with marks");
		}
	}
	
public class ObjectCreation {
public static void main(String[] args) {
	Students s1 = new Students();
//	s1.name = "Rahuli";
	s1.study();
	
}
}
