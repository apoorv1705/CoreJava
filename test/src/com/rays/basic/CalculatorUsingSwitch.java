package com.rays.basic;
import java.util.Scanner;

public class CalculatorUsingSwitch {
public static void main(String[] args) {
	Scanner sc = new Scanner (System.in);
	
	System.out.println("enter first no ");
	int  a = sc.nextInt();
	
	System.out.println("enter second no");
	int b = sc.nextInt();
	
	System.out.println("enter the operator");
	String opr = sc.next();
	
	switch(opr) {
	case "+" :
		System.out.println("result " + (a+b));
		break;
	case"-" :
		System.out.println("result " + (a-b));
		break;
	case"*" :
		System.out.println("result " + (a*b));
		break;
	case "/":
		System.out.println("result " +(a/b));
		break;
	case "%":
		System.out.println("result"+ (a%b));
	case "a3":
		System.out.println("result"+ (a*a*a));
	}sc.close();
	
	
		
}
}
