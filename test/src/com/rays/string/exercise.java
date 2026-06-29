package com.rays.string;


public class exercise {
public static void main(String[] args) {
	int no = 14;
	int steps = 0;
	
	
	while (no!=0) {
		
		if (no%2==0) {
		no/=2;
			steps++;
		}
		
		else {
		no=(no-1);
			steps++;
			
		}
	
		
		
	}

	
	System.out.println(steps);
	

}
}