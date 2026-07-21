package com.rays.OOPS;

import java.time.LocalDate;
import java.time.Period;

public class TestTimePeriod {
public static void main(String[] args) {
	
	LocalDate todaysDate = LocalDate.now();
	
	System.out.println("todays date :"+todaysDate);
	
	LocalDate dob = LocalDate.of(2005, 05, 17);
	
	System.out.println("date of birth "+ dob);
	
	Period period = Period.between(todaysDate, dob);
	
	System.out.println("\t");
	
	System.out.println("age :"+ period);
}

}
