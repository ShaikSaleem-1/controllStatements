package com.codegnan.controlstatements;

import java.util.Scanner;

public class Bankbalance1 {
		    public static void main(String[] args) {
		        Scanner scanner= new Scanner(System.in);
		        System.out.println("enter your ac blc");
		        double acblc = scanner.nextDouble();
		        System.out.println("enter withdrawal amount");
		        double WthAmount=scanner.nextDouble();
		        if (WthAmount%100==0 && WthAmount>=500 && WthAmount<=acblc ){
		            acblc -=WthAmount;
		            System.out.println("withdrawal succesfull:"+ WthAmount + ",remaining ac blc is:" +acblc);
		        }else{
		            System.out.println("insufficient funds");
		        }
		    }
}
		    
		


	


