import java.util.Scanner;

class Student{
	private int id;
	private String name;
	private int marks;
	private String college;
	
	public void setData(int id, String name, int marks, String college) {
		
		if(id >0) {
		this.id= id;
		}
		else {
			System.out.println("Invalid ID");
		}
		
		if(name.length()> 3) {
		this.name= name;
		}
		else {
			System.out.println("Invalid Name Length");
		}
		
		if(marks >50) {
		this.marks= marks;
		}
		else {
			System.out.println("Makrs is less than 50 ");
		}
		
		if(college.length()> 3){
		this.college= college;
		}
		else {
			System.out.println("Invalid College Name");
		}
	}
	
	
	public int getId() {
		return this.id;
		}
	public String getName() {
		return this.name;
		}
	public int getMarks() {
		return this.marks;
		}
	public String getCollege() {
		 return this.college;
		}
	
	
	
	
	
	public void study() {
		 System.out.println(getId() + " : " +getName() + " : "+ getMarks() + " : "+ getCollege() + " is studing");
	}
}

public class StudentApp {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		Student s1 = new Student();
		System.out.println("Enter the student data as id : name : marks : college");
		s1.setData(sc.nextInt(), sc.next(), sc.nextInt(), sc.next());
		
	    System.out.println(s1.getId() + " : " + s1.getName() + " : "+ s1.getMarks() + " : "+ s1.getCollege());
	    
//	        s1.study();
	    
		
		
	}

}
