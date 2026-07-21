package com.rays.basic;

import java.util.Scanner;

public class InputUsingScanner {

	
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("enter the no ");
	int no = sc.nextInt(); 
	
	System.out.println("enter a name  value ");
	String name =sc.next();
	
	System.out.println("you have entered :" + no);
	System.out.println("the name you have entered is:"+ name);
	
	sc.close();
}
}
