package com.codegnan.controlstatements;

import java.util.Scanner;

public class CountofNumbers {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter any number");
		int number=scanner.nextInt();
		int digitSum=0;
		
		while(number>0) {
			int lastDigit=number%10;
			
			number /=10;
			digitSum++;
		}
System.out.println(digitSum);
	}

}

