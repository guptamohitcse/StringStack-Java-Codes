package assignment;

import java.util.Scanner;

public class AmicableNumbers {

    static int sumOfDivisors(int num) {
        int sum = 0;
        for (int i = 1; i <= num / 2; i++) {
            if (num % i == 0) {
                sum = sum + i;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        if (a != b && sumOfDivisors(a) == b && sumOfDivisors(b) == a)
            System.out.println(a + " and " + b + " are Amicable Numbers");
        else
            System.out.println(a + " and " + b + " are not Amicable Numbers");
    }
}