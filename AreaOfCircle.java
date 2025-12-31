package com.ArithmeticOperation;

import java.util.Scanner;
public class AreaOfCircle {
	public static void main(String [] args)
	{
		double r;
		double area;
		double perimeter;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Area of circle:");
		r = sc.nextDouble();
		area = 3.14*r*r;
		perimeter = 2*3.14*r;
		System.out.println("Area of Circle is:"+area);
		System.out.println("Perimeter of Circle:"+perimeter); 
	}
}
