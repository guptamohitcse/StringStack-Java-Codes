package controlconstructs;

import java.util.Scanner;

public class Demo {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter the age");
	int age = sc.nextInt();
	if(age>=18) {
		System.out.println("hello user");
		System.out.println("you are eligible");
	}
	else {
		System.out.println("bye bye user");
		System.out.println("you are not eligible");
	}
	System.out.println("Astala Vista");
	System.out.println("take care..");
}
}
