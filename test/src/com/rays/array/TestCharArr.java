package com.rays.array;

public class TestCharArr {
public static void main(String[] args) {
	
	 char [] arr = {'s','t','r','r','p'};
	 System.out.println("first element of arr : "+ arr[0]);
	 System.out.println("-----------");
	 
	 
	 for (int i = 0; i < arr.length; i++) {
		 
		 System.out.println("elements of thr arr "+arr[i]);
		 
		
	}
	 System.out.println("-----------");//for each loop stores every character into newArr
	 for(char newArr:arr) {
		 System.out.println(newArr);
	 }
	 
	 
	 
}
}
