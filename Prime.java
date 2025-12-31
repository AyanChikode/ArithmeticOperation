package com.ArithmeticOperation;

import java.util.Scanner;
public class Prime {
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		int num = sc.nextInt();
		int cnt = 2;
		while(cnt<num) {
			
			if(num%cnt==0) {
				
				break;
				
			}
			cnt++;
		}
		
		if(cnt==num){
			System.out.println(num + "= Number is Prime");
		}else {
			System.out.println(num + "= Number is not prime");
		}
	}
}
