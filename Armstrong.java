package com.codegnan.controlstatements;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        System.out.println("Enter any number:");
        int originalNumber = scanner.nextInt();
        int inputNumber = originalNumber;
        int result=0;

        int n= String.valueOf(inputNumber).length();//count the no.of digits
        while (inputNumber != 0) {
            int digits = inputNumber % 10;
            result += Math.pow(digits,n);
            inputNumber /= 10;
        }

        if (originalNumber == result) {
            System.out.println("It is a armstrong:"+originalNumber);
        } else {
            System.out.println("It is not a armstrong: " + originalNumber);
        }
	}
}
