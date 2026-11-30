package assignment;

import java.util.Scanner;

public class FriendlyPair {

    static int sumOfAllDivisors(int num) {
        int sum = 0;
        for (int i = 1; i <= num; i++) {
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

        long sigmaA = sumOfAllDivisors(a);
        long sigmaB = sumOfAllDivisors(b);

        // sigmaA / a == sigmaB / b  →  sigmaA * b == sigmaB * a
        if (a != b && sigmaA * b == sigmaB * a)
            System.out.println(a + " and " + b + " are a Friendly Pair");
        else
            System.out.println(a + " and " + b + " are not a Friendly Pair");
    }
}
