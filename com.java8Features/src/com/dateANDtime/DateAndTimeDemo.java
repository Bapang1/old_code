package com.dateANDtime;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Month;
import java.util.Date;

public class DateAndTimeDemo {
	public static void main(String []args) {
		LocalDate ld = LocalDate.now();
		Date d = new Date();
		System.out.println(d);
		System.out.println(ld.of(1993, Month.NOVEMBER, 12));
		
		LocalTime lt = LocalTime.now();
		System.out.println(lt);
		System.out.println(lt.of(12, 45,58,100));
	}

}
