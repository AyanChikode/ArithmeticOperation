package com.ArithmeticOperation;

import java.util.Scanner;
public class celsius {
	public static void main (String [] args)
	{
		double cel;
		double fer;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Celsius:");
		cel = sc.nextDouble();	
		fer= (cel*9/5)+32;
		System.out.println("Fahrenheit is:"+fer);
	}
}