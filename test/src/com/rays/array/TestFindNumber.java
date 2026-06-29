package com.rays.array;
import java.util.Scanner;

public class TestFindNumber {
public static void main(String[] args) {
	
	int[] arr = {22,21,6,56,43,69};
	int count = 0 ;
	Scanner sc = new Scanner(System.in); 
	System.out.println("enter the num you want to check if its there in the array or not ");
	
	int num = sc.nextInt();
	
	for (int i = 0; i < arr.length; i++) {
		if (arr[i] == num) {
			count++;
			}
	}
	
	if (count>0) {
		System.out.println(num+ " is there in the array");
			
	} else {
		System.out.println("there is no such no in the array");

		}
		
	}
}

 