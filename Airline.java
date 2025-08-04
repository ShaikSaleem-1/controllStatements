package com.codegnan.controlstatements;

import java.util.Scanner;

public class Airline {

	public static void main(String[] args) {
	 Scanner scanner=new Scanner(System.in);
	 double basePrice=5000;
	 double finalPrice=0;
	
	 
	 System.out.println("Enter the passengerType:(senior/child/adult/)");
	 String passengerType=scanner.next();
	 if (passengerType.equals("child")){
		finalPrice= basePrice*0.50;
	 }else if(passengerType.equals("adult")){
			finalPrice= basePrice;
	}else if (passengerType.equals("senior")){
		finalPrice= basePrice*0.20;
	}
	 
	 System.out.println("Enter your booking time:(Early/Normal/lastMinute)");
	  String bookingTime=scanner.next();
	 
	 if (bookingTime.equals("early")) {
		 finalPrice*=0.10;
	 }else if (bookingTime.equals("normal")) {
	 }else if (bookingTime.equals("lasttime")) {
		 finalPrice*=0.20;
	 }
	 System.out.println("your finalTicket price is:"+ finalPrice);
	}
}
