package com.regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EmailValidation {
	
	public static void main(String[]args) {
		String s="eva123@gmail.com";
		String exp = "[a-z][a-z 0-9]+@[a-z]+mail[.]com";
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);
		if(m.matches()) {
			System.out.println("Valid Email Id");
		}
		else {
			System.out.println("Not Valid Email Id");
		}
	}

}
