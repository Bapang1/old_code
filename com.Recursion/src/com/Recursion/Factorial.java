package com.Recursion;
import java.util.Scanner;

public class Factorial {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter The Number:");
		int num =scn.nextInt();
		int fact =toFact(num);
		System.out.println("Factorial "+ num +" of "+fact );
	

	}
	public static int  toFact(int num) {
		if(num>=1) {
		return num*toFact(num-1);
		}
		return 1;
		
	}

}
