package com.rays.array;
import java.util.Scanner;

public class NoteCount {
public static void main(String[] args) {
	Scanner  sc  = new Scanner (System.in);
	
	System.out.println("enter the amount");
	
	int amount = sc.nextInt();

	
	int[] notes = {100,50,20,10,5,2,1}; 
	
	int count = 0;
	
	for (int note :notes) {//for each loop stores single variable in the note and compares the value every single time 
		count = amount / note;
		if (count>0) {
			System.out.println("totall no of note "+ note +"is"+ count);
			
		}
		
		amount %= note;
		
		
	}sc.close();
}
}