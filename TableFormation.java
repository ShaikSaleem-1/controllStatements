package com.codegnan.controlstatements;

import java.util.Scanner;

public class TableFormation {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter any number");
		int num=scanner.nextInt();
		for(int i=1;i<=10;i++){
			int table=num*i;
			System.out.println(table);
		}
	}
}
