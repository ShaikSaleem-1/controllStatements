package com.codegnan.controlstatements;

import java.util.Scanner;

public class MobilePlans {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter your plan");
		int plan = scanner.nextInt();
		if (plan<=100) {
			System.out.println("your plan is basic plan ");
		}else {
			if (plan>100&&plan<300) {
				System.out.println("your plan is standard plan");
			}else {
			if (plan>300&&plan<500) {
				System.out.println(" your plan is premium plan");
			}else {
				if (plan>=500) {
					System.out.println(" your plan is unlimited");
				}
				System.out.println("plan");
			}
			}
		}
	}
}
			
			
			
		
	


