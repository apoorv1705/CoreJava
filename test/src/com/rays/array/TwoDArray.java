package com.rays.array;

public class TwoDArray {
public static void main(String[] args) {
	int[][]arr = new int [10][10];
	
	for (int i = 0; i < arr.length; i++) { //ROW
		
		for (int j = 0; j < arr.length; j++) {//COLUMN
			
			arr[i][j] = (i+1) *(j+1);
			
			System.out.println(arr[i][j] + "\t");
			
		}
		System.out.println();
	}
}
}
