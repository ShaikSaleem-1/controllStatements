package com.codegnan.controlstatements;

import java.util.Scanner;

public class ParkingfeeCollection {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("Enter Vehicle Type(car/bike/truck)");
		String vehicleType=scanner.nextLine();
		
		System.out.println("Enter the no.of Hours you parked");
		int hours=scanner.nextInt();
		double parkingFee=0;
			if(vehicleType.equals("car")){
				parkingFee=50*hours;
			}else if(vehicleType.equals("bike")) {
					parkingFee=30*hours;
				}else if(vehicleType.equals("truck")) {
						parkingFee=100*hours;
					}
	
					if(hours>=5&&hours<=17) {
						System.out.println("you got a discount of 20%");
						parkingFee -= (0.20*parkingFee);
					}
					
					if(hours>=18&&hours<=24) {
						System.out.println("your vehicle parked more than few hours so you got a surcharge of 50%");
						parkingFee += (0.50*parkingFee);
					}
					System.out.println("your final parkingFee is:"+parkingFee);
	}
}

					
	

			
		
	

			
		
			
		
		

