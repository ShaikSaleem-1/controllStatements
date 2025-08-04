package com.codegnan.controlstatements;

import java.util.Scanner;

public class FiveFactorial {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter any number");
		int factorial=1;
		int number=scanner.nextInt();
		for(int i=1;i<=number;i++) {
			 factorial =factorial * i;
		System.out.println(factorial);
		}
	}
}




