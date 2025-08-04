package com.codegnan.controlstatements;

import java.util.Scanner;

public class CharactertoUniqueMethod {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter a character");
		char ch=scanner.next().charAt(0);
		System.out.println((int)ch);//implicit type casting because small to big 
		

	}

}
