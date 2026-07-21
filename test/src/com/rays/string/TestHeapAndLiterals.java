package com.rays.string;

public class TestHeapAndLiterals {
public static void main(String[] args) {
	//when we create a string using "" it goes to the literal pool
	//when we create a string using new keyword its goes to the heap memory(new memory allocated)
	
	String s1 = "Messi";
	String s2 = "Messi";
	
	String s3 = new String ("Messi");
	String s4 =  new String ("Messi");
	
	System.out.println(s1 == s2);//compares memory allocation if the memory allocation is same : TRUE
	System.out.println(s3 == s4);
	
	System.out.println(s1.equals(s2));//.equals compares the values inside the string  not the memory allocation
	System.out.println(s3.equals(s4));
}
}