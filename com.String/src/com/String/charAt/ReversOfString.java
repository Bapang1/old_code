package com.String.charAt;

public class ReversOfString {
	public String revers(String s) {
		String temp = " ";
		for(int i=s.length()-1;i>=0;i--) {
			temp+=s.charAt(i);
		}
		return temp;
	}
	
	public static void main(String [] args) {
		String s = "java";
		//String s1 = "java is esey";
		ReversOfString rs = new ReversOfString();
		System.out.println(s);
		System.out.println("------------------------");
		System.out.println(rs.revers(s));
	}

}
