package com.codegnan.controlstatements;

import java.util.Scanner;

public class DvisiblebyFive {
	public static void main(String[] args) {
			Scanner scanner=new Scanner(System.in);
			System.out.println("enter your number");
			int num = scanner.nextInt();
			if(num%5==0) {
				System.out.println("given number is divisible by 5");
			}else {
				System.out.println("given number is not divisible by 5");
			}
	}
}
			
	


	


