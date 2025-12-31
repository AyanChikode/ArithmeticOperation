package com.ArithmeticOperation;

import java.util.Scanner;
public class Percent {
	
	public void show(double sum)
	{
		double percentage = (sum/400)*100;
		System.out.println("Percentage is=" +percentage);
	}
	public static void main(String []args)
	{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Your Percentage:");
	int s1= sc.nextInt();
	int s2= sc.nextInt();
	int s3= sc.nextInt();
	int s4= sc.nextInt();
	double sum = s1+s2+s3+s4;
	System.out.println("sum is:"+sum);
	Percent p = new Percent();
	p.show(sum);
	}
}
