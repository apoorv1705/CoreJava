package com.rays.string;


public class CountDigit {
	
public static void main(String[] args) {
	
	String  str = "1j2leguo2r34u4nkrgi1021i20u2";
	int count = 0;
	
	for (int i = 0; i <str.length(); i++) {
		if (Character.isDigit(str.charAt(i))) { // charat is used to get a value from its index mentioned 
			count++;
		}
	}System.out.println("total digit in the strings are " + count);
	
		
	
}
}