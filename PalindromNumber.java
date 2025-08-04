package com.codegnan.controlstatements;

import java.util.Scanner;

public class PalindromNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter any number:");
        int originalNumber = scanner.nextInt();
        int inputNumber = originalNumber;

        int reverseNumber = 0;
        while (inputNumber != 0) {
            int digits = inputNumber % 10;
            reverseNumber = reverseNumber * 10 + digits;
            inputNumber = inputNumber / 10;
        }

        if (originalNumber == reverseNumber) {
            System.out.println("It is a palindrome: " + originalNumber);
        } else {
            System.out.println("It is not a palindrome: " + originalNumber);
        }
    }
}	