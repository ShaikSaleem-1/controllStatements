package com.codegnan.controlstatements;

import java.util.Scanner;

public class AtmExample {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		int pinNum=1234;
		double balance=5000;
		int choice;
		System.out.println("enter pin");
		int pin =scanner.nextInt();
		if(pin!=1234) {
			System.out.println("please provide correct pin");
			return;
	}
		do {
			System.out.println("==========================");
			System.out.println("==========Atm Menu================");
			System.out.println("=========1.deposit============");
			System.out.println("=========2.Withdraw=========");
			System.out.println("=========3.CheckBalance=======");
			System.out.println("=========4.Exit====");
			System.out.println("==========================");
			System.out.println("enter your choice");
			 choice=scanner.nextInt();
			switch(choice) {
			case 1:
				System.out.println("please enter your deposit amount");
				double depositAmount = scanner.nextDouble();
				if(depositAmount<500) {
					System.out.println("please deposit more than 500 rs");
				}else {
					if(depositAmount % 100!=0){
						System.out.println("please deposit more than 100 like(700,900,1000)");
					}else {
						balance += depositAmount;
						System.out.println("deposit susccessfully"+depositAmount+"your new balanceis:"+balance);
					}
				}
				break;
			case 2:
				System.out.println("please enter your withdraw amount");
				double wthAmount = scanner.nextDouble();
				if(wthAmount<500) {
					System.out.println("please wthdraw more than 500 rs");
				}else {
					if(wthAmount % 100!=0){
						System.out.println("please withdraw more than 100 like(700,900,1000");
					}else {
						if(wthAmount>balance) {
							System.out.println("insufficient balance");
						}else {
							balance -= wthAmount;
						System.out.println("withdraw susccessfully:" +wthAmount+"your new balanceis:"+balance);
						}
					}
				}
				break;
			case 3:
				System.out.println("your account balance is:"+balance);
				break;
			case 4:
				System.out.println("Exixting......thankyou for using ATM");
				break;
			}
		}while(choice != 4);
	}
}
		


