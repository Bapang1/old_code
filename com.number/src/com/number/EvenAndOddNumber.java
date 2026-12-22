package com.number;

import java.util.Scanner;

public class EvenAndOddNumber {
	public static void main(String [] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter The First Number:");
		int st=scn.nextInt();
		System.out.println("Enter The End Number:");
		int end=scn.nextInt();
		System.out.println("Enter The Check Number:");
		String s=scn.next();
		for(int i=st;i<=end;i++) {
		switch (s) {
		
		case "Even": {
			
				if(i%2==0) {
					System.out.println(i);
				}
				break;
			
		}
		case "Odd": {
			
				if(i%2!=0) {
					System.out.println(i);
				}
				break;
			
		}
		default: System.out.println("Invalid Enter Valu");
			
		}
		}
	}

}
