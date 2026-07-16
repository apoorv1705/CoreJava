package io;

import java.util.Scanner;


public class TestScanner {
	public static void main(String[] args) {
		
	
	
	Scanner sc = new Scanner(System.in);
	
	//int value 
	int intValue;
	System.out.println("enter the no ");
	intValue =sc.nextInt();
	System.out.println("entered value : " +intValue);
	
	
	//float value 
	float fValue ;
	System.out.println("enter the whole decimal no ");
	fValue = sc.nextFloat();
	System.out.println("value entered : " +fValue);
	
	
	//double value 
	double dValue ;
	System.out.println(" enter the double value ");
	dValue  = sc.nextDouble();
	System.out.println("value entered : " +dValue);
	
	sc.nextLine();
	
	//string input(full line)
	String sValue ;
	System.out.println("enter the line ");
	sValue = sc.nextLine();
	System.out.println("value entered : " +sValue);
	
	//String input (single word)
	String word;
	System.out.println("enter a char ");
	 word = sc.next();
	 System.out.println("value entered : " +word);
	
	 
	 sc.close();
}
}