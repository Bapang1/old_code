package com.String.charAt;

public class UperLowerNumberSpacailCount {
	public static void main(String [] args) {
		String s = "AyVaK@123ui";
		int upper = 0;
		int lower = 0;
		int number =0;
		int spcail = 0;
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(ch>='A' && ch<='Z') upper++; 
			else if(ch>='a' && ch<='z') lower++;
			else if(ch>='0' && ch<='9') number++;
			else spcail++;
		}
		System.out.println("uper case count is "+ upper);
		System.out.println("Lower case count is "+lower);
		System.out.println("number count is "+number);
		System.out.println("Spacail count is"+spcail);
		
	}

}
