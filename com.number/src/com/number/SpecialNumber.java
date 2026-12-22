package com.number;

import java.util.Scanner;

public class SpecialNumber {
	static int sum=0;
	static int mul=1;
	
	public static boolean toSpecial(int n) {
	
		for(int i=1;i<=n/2;i++) {
			if(n%i==0) {
				sum+=i;
				mul*=i;
			}
		}
		if(sum==mul) {
			return true;
		}
		else return false;
	}

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter The Number:");
		int n=scn.nextInt();
		if(toSpecial(n)) {
			System.out.println(n+" This Number is Special Number");
		}else {
			System.out.println(n+" This Number is Not a Special Number");
		}

	}

}
