package com.regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MobileNumberValidation {
	public static void main(String[]args) {
		String s = "Eva9475522376";
		String exp = "[6789][0-9]{9}";
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);
		if(m.find()) {
			System.out.println(m.group());
		}
			
		
//		if(m.matches()) {
//			System.out.println("Valid Mobile Number");
//		}
//		else {
//			System.out.println("Not a Valid Mobile Number");
//		}
	}

}
