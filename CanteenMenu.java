package com.codegnan.controlstatements;

import java.util.Scanner;

public class CanteenMenu {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("welcome to our hotel");
		int order=0;
		int quantity=0;
		int choice;
		do {
			System.out.println("==================== ");
			System.out.println("=====1.view menu====== ");
			System.out.println("=====2.order items==== ");
			System.out.println("=====3.view bill======");
			System.out.println("=====4.exit========== ");
			System.out.println("================== ");
			System.out.println("enter your choice");
			choice = scanner.nextInt();
			switch(choice) {
			case 1:
			System.out.println("1.tea-Rs10");
			System.out.println("2.cofee-Rs15");
			System.out.println("3.samosa-Rs20");
			break;
			case 2:
				System.out.println("Enter item number from (1-3)");
				order =scanner.nextInt();
				System.out.println("Enter quantity");
				quantity =scanner.nextInt();
				if (order == 1) {
					System.out.println(quantity +"tea added");
				}else {
					if (order == 2) {
						System.out.println(quantity+"cofee added");
					}else {
						if(order == 3) {
							System.out.println(quantity+"samosa added");
						}
					}
				}
			    break;
			case 3:
				double amount=0;
				if (order==1) {
					amount=(10*quantity);
					System.out.println( quantity + "*Tea="+amount);
				}else if(order==2){
					amount=(15*quantity); 
					System.out.println(quantity + "*cofee=" +  amount);
				}else if (order==3) {
					amount=(20*quantity);
					System.out.println(quantity + "*samosa="+  amount);
				}
				double subtotal = amount;
				System.out.println("subtotal is :"+subtotal);
				double gstTax = 0.05*amount;
				System.out.println("tax="+gstTax);
				double total= gstTax + subtotal;
				System.out.println("total="+total);
			case 4:
				System.out.println("Thankyou!sir for ordering ");
				System.out.println("exit");
				break;
			}
	}while(choice!=4);
	}
}
