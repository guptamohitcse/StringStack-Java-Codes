
public class Launch {
public static void main(String[] args) {
	Student s1 = new Student();
	s1.name = "ramu";
	s1.age = 22;
	s1.gender = "male";
	s1.marks = 99;
	s1.eat();
	s1.sleep();
	s1.study();
	System.out.println("-------------");
	
	Student s2= new Student();
	s2.name = "Sita";
	s2.age = 21;
	s2.gender = "Female";
	s2.marks = 46;
	s2.study();
	s2.eat();
	s2.study();
}
}
