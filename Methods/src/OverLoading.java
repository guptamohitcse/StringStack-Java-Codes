
public class OverLoading {
public static int add(int a, int b) {
	return a+b;
}
public static int add(int a , int b, int c) {
	return a+b+c;
}
public static double add(double a , int b, int c) {
	return a+b+c;
}
public static double add(double a ,double c) {
	return a+c;
}

public static void main(String[] args) {
	System.out.println(OverLoading.add(12,12));
	System.out.println(OverLoading.add(12,12,12));
	System.out.println(OverLoading.add(12.11,12,12));
	System.out.println(OverLoading.add(12.11, 12.11));
}
}
