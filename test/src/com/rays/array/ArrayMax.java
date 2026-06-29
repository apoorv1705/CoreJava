package com.rays.array;

public class ArrayMax {
public static void main(String[] args) {
	
	int [] arr = {22,32,43,54,65,99,22};
	
	int max = 0;
	
	for (int i = 0; i < arr.length; i++) {
		if (max <arr[i]) {
			max = arr[i];
			
			
			
		}System.out.println("highest value in the ARR is :" + max);
		
	}
	
}
}
