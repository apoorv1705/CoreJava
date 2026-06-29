package com.rays.OOPS;

import java.time.LocalDate;

public class TestLocalDate {
public static void main(String[] args) {
	
	LocalDate now =LocalDate.now();//string local date value in  now var
	
	System.out.println("todays date :" + now);
	
	System.out.println("day of week " + now .getDayOfWeek());
	System.out.println("day of month" + now.getDayOfMonth());
	System.out.println("day of year" + now.getDayOfYear());
	System.out.println("month" + now.getMonth());
	System.out.println("present year" + now.getYear());
	
	
	LocalDate dob = LocalDate.of(2005,05,17);
	
	System.out.println("date of birth " + dob);
	System.out.println("day of week "  + dob.getDayOfWeek());
	System.out.println("day of month " + dob.getDayOfMonth()) ;
	System.out.println("day of year "+ dob.getDayOfYear());
	System.out.println("month "+ now.getMonth());
	System.out.println("dob year "+ now.getYear());
	System.out.println("-----------------");
	
	
	System.out.println("current age:" + (now.getYear() - dob.getYear()));
	
	
}
}
