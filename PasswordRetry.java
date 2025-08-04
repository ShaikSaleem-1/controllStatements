package com.codegnan.controlstatements;

import java.util.Scanner;

public class PasswordRetry {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		String password="admin123";
		int attempts=0;
		boolean success=false;
		while(attempts<3) {
			System.out.println("enter pasword");
			String input=scanner.next();
			if(input.equals(password)) {
				success=true;
				break;
			}else {
				System.out.println("incorrect password");
				attempts++;
			}
		}
			if(success) {
				System.out.println("login succesfull");
			}else {
				System.out.println("failed many times! PLEASE TRY AFTER 24 HOURS");
			}
		}
	}
			
		
	


