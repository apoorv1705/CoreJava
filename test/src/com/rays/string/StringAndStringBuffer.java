package com.rays.string;

public class StringAndStringBuffer {
	public static void main(String[] args) {
		String name ="sunRays"; // strings are immutable
		
		System.out.println(name );
		System.out.println(name.replace('s', 't'));
		System.out.println(name );  //since strings are immutable values remain same after replacing also
		
		
		//stringbuffer are mutable and after appending value to it the variable will contain the new value into it 
		StringBuffer name2 = new StringBuffer("sunRays");
		
		System.out.println(name2);
		System.out.println(name2.append("institute"));
		System.out.println(name2);
	}

}
