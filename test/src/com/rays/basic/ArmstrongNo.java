package com.rays.basic;

public class ArmstrongNo {
	public static void main(String[] args) {
		int num=14;
		
		int a =num %10;
		int b = (num/10)%10;
		int c = (num/100);
		
		int sum = a*a*a +b*b*b + c*c*c;
				System.out.println(sum);
		
	}

}
