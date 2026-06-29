package com.rays.array;

public class TestArray {
public static void main(String[] args) {
	int [] arr = {5,10,15,20,25};
	
	
	//array is a collection of same types of element stored in same memory allocation
	
	System.out.println("lenght for the arr " + arr.length);
	
	System.out.println(arr[0] + ", " + arr[1]+ ","+arr[2] + ", " + arr[3]+ "," + arr[4]);
	
	for (int i = 0; i < arr.length; i++) {
		
		System.out.println(i+ "="+arr[i] );
		
	}

}
}
