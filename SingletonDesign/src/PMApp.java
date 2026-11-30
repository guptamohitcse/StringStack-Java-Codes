
class PrimeMinister{
	
	int id;
	int tenure;
	String name;
	

	private static PrimeMinister ref;
	
	private PrimeMinister(int id, int tenure, String name) {
		this.id = id;
		this.tenure = tenure;
		this.name = name;
}
	public static  PrimeMinister getInstance(int id , int tenure , String name) {
		if(ref == null) {
			ref = new PrimeMinister(id, tenure, name);
		}
		return ref;
	}
}

public class PMApp {
public static void main(String[] args) {
	PrimeMinister p1 = PrimeMinister.getInstance(1,25,"Modi");
	System.out.println(p1);
	System.out.println(p1.id + " : " + p1.name + " : "+ p1.tenure);
	
	System.out.println("=======================================");
	
	PrimeMinister p2 = PrimeMinister.getInstance(2,10``````````````````,"RAHUL");
	System.out.println(p2);
	System.out.println(p2.id + " : " + p2.name + " : "+ p2.tenure);
}
}
