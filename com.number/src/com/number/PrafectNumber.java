package com.number;

import java.util.Scanner;

public class PrafectNumber {
	
	static int sum=0;
	
	public static int isprafect(int n) {
		for(int i=1;i<=n/2;i++) {
			if(n%i==0) {
				sum+=i;
			}
		}
		return sum;
	}

	public static void main(String[] args) {
		Scanner scn= new Scanner(System.in);
		System.out.println("Enter The Number:");
		int n=scn.nextInt();
		sum=isprafect(n);
		if(sum==n){
			System.out.println(n+" This Number is Perfect Number");
		}
		else {
			System.out.println(n+" This Number is not a Perfect Number");
		}

}
}
