package com.number;

import java.util.Scanner;

public class PrimeNumber {
	public static boolean isPrime(int n) {
		if(n<2) return false;
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				return false;
			}	
		}
		return true;
	}

	public static void main(String[] args) {
		
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter The Number:");
		int n=scn.nextInt();
		if(isPrime(n)) {
			System.out.println(n+" This Number is a Prime Number");
		}
		else {
			System.out.println(n+" This Number is not a Prime Number");
		}
		

	}

}
