package com.number;

public class Fibonic {
	public static void main(String [] args) {
	int number=10;
	int a=0, b=1;
	for(int i=1;i<=number;i++) {
		System.out.println(a);
		int c=a+b;
		a=b;
		b=c;
		}
	
	
	}

}
