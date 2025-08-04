package com.codegnan.controlstatements;

import java.util.Scanner;

public class ElectricityBill {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		
		double totalCost=0;
		double tax=0;
		char youare;
		double discount=0;
		
		
		System.out.println("Enter your Electricity Bill units:");
		int units=scanner.nextInt();
		if(units>=0 && units<=100) {
			totalCost=units*1.50;
			System.out.println("Your Electricity bill is:"+totalCost);
		}else {
			if(units>=101 && units<=200) {
				totalCost=units*2.00;
				System.out.println("Your Electricity bill is:"+totalCost);	
			}else {
				if(units>=200 && units<=300) {
					totalCost=units*3.00;
					System.out.println("Your Electricity bill is:"+totalCost);
				}else {
					if(units>300) {
						totalCost=units*5.00;
						System.out.println("Your Electricity bill is:"+totalCost);
					}
					
						if(totalCost>1000) {
							tax=0.10*totalCost;
							totalCost += tax;
							System.out.println("Your electricity bill is more than 1000rs 10%tax will  be added="+totalCost);
						}
						
							System.out.println("Are you a senior:(y/n)");
							youare = scanner.next().charAt(0);
							
						if(youare == 'y') {
							discount=0.05*totalCost;
							totalCost-=discount;
								System.out.println("discount is applied="+discount);
							}else {
								if(youare =='n') {
									discount= 0;
									totalCost-=discount;
									System.out.println("discount is not applied="+discount);
								}
							}
						System.out.println("total electricity bill="+totalCost);
						scanner.close();
				}
			}
		}
	}
}
				
							
				
	
		


				
			
		
	


