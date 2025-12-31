package com.ArithmeticOperation;
import java.util.Scanner;

public class Profit_Loss {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Cost Price (CP): ");
        double cp = sc.nextDouble();

        System.out.print("Enter Selling Price (SP): ");
        double sp = sc.nextDouble();

        if (sp > cp) {
            double profit = sp - cp;
            System.out.println("You made a Profit of: " + profit);
        } 
        else if (cp > sp) {
            double loss = cp - sp;
            System.out.println("You incurred a Loss of: " + loss);
        } 
        else {
            System.out.println("No Profit, No Loss.");
        }
    }
}
