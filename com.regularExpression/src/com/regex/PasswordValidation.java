package com.regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PasswordValidation {

	public static void main(String[] args) {
		String s = "Eva45@45";
		String exp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[^@#><!$]).{6,8}";
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);
		if(m.matches()) {
			System.out.println("Valid Password");
		}
		else {
			System.out.println("Not Valid Password");
		}

	}

}
