package com.codegnan.controlstatements;

import java.util.Scanner;

public class LeapyearorNot {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter your year");
		int year = scanner.nextInt();
		if(year%4==0) {
			System.out.println("it is a leap year");
		}else {
			System.out.println("it is not a leap year");
		}
	}
}
