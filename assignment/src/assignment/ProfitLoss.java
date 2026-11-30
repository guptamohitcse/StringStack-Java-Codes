package assignment;

import java.util.Scanner;
public class ProfitLoss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter cost price: ");
        int costPrice = sc.nextInt();
        System.out.print("Enter selling price: ");
        int sellingPrice = sc.nextInt();

        if (sellingPrice > costPrice) {
            System.out.println("Profit of " + (sellingPrice - costPrice));
        } else {
            System.out.println("No Profit");
        }
    }
}