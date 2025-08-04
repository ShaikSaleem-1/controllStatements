package com.codegnan.controlstatements;

import java.util.Scanner;

public class MovieticketBooking {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		 String movieName;
		 int tickets;
		 double totalAmount=0;
		 char continueBooking;
		 do {
			System.out.println("enter movie name"); 
			movieName=scanner.next();
			
			System.out.println("enter no.of tickets");
			 tickets = scanner.nextInt();
			
			double pricePerTicket=140;
			double cost=tickets*pricePerTicket;
			totalAmount+=cost;
			
			System.out.println("booked"+tickets+"ticketsfor"+movieName+"cost"+cost);
			System.out.println("do you want to book some other movie tickets:(y/n)");
			continueBooking =scanner.next().charAt(0);
		 }while(continueBooking =='y');
		 System.out.println("total booking amount:"+totalAmount);
	}
}


