package com.rays.basic;

public class CalculatorUsingSwitch {
public static void main(String[] args) {
	String opr=("/");
	
	int a = 6;
	int b = 3;
	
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
	}
	
		
}
}
