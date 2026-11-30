
public class Problem1 {
	
	public static String compare(int a , int b) {
		String ans = (a>b)?"a is greater": "b is greater";
		return ans;
	}
	public static int leftShift(int number, int k) {
		int result = (number << k);
		return result;
	}
public static void main(String[] args) {
//	String result = Problem1.compare(20,30);
//	System.out.println(result);
	int answer = Problem1.leftShift(4, 1);
	System.out.println(answer);
	
	
}
}
