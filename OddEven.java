package com.codegnan.controlstatements;

import java.util.Scanner;

public class OddEven {

	public static void main(String[] args) {
			Scanner scanner=new Scanner(System.in);
			System.out.println("enter your number");
			int num = scanner.nextInt();
			if(num%2==0) {
				System.out.println("it is a  even number");
			}else {
				System.out.println("it is a odd number");
			}
	}
}
		
	


	


