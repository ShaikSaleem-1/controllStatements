package com.codegnan.controlstatements;

import java.util.Scanner;

public class WishMessage {
	public static void main(String[] args) {
	Scanner scanner=new Scanner(System.in);
	System.out.println("enter the time in hours:");
	int time=scanner.nextInt();
	if (time>=4&&time<=12) {
		System.out.println("hello kousar good mrng");
	}else {
		if(time>=12&&time<=16) {
			System.out.println("hello kousar good afternoon");
		}else {
		if (time>=17&&time<=20) {
			System.out.println("hello kousar good evening");
		}else {
			if(time>=21) {
				System.out.println("hello kousar good night");
			}
			System.out.println(time);
		}
		}
	}
	}
}
		
	
	

