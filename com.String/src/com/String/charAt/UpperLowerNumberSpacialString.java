package com.String.charAt;

public class UpperLowerNumberSpacialString {
	public static void main(String [] args) {
		String s = "RamaNA@123Java#";
		String uc = " ";
		String lc = " ";
		String nc = " ";
		String sp = " ";
		
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(ch>='A' && ch<='Z') uc+=ch;
			else if(ch>='a' && ch<='z') lc+=ch;
			else if(ch>'0' && ch<='9') nc+=ch;
			else sp+=ch;
		}
		System.out.println("Upper case = "+uc);
		System.out.println("Lower case = "+lc);
		System.out.println("Spacial case = "+sp);
		System.out.println("NUmber is "+nc);
	}

}
