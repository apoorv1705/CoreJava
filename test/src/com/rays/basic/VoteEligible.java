package com.rays.basic;
import java.util.Scanner;

public class VoteEligible {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter your age ");
		int age = sc.nextInt();
		
		switch(age) {
		
		case(19):
			System.out.println("eligible to vote ");
			break;
		case(17):
			System.out.println("not eligible to vote ");
			break;
		case(18):
			System.out.println("come back next year");
			break;
			
		default:
			System.out.println("might be eligible or not ");
			
		}sc.close();
	}


}
