package com.rays.basic;

public class TestString {
	public static void main(String[] args) {
		String name = "Mutthu Swami Iyar ";
		
		
		System.out.println("name = " + name);
		
		System.out.println("lenght = " + name.length());//gives total word count with space 1 to ....
		
		System.out.println("4th char is " + name.charAt(4)); //gives char at specifies place starts from 0
		
		System.out.println("first index of a is :"  + name.indexOf('a'));//give the place of character from 0
		
		System.out.println("last index of a is " + name.lastIndexOf('a'));//index value from last 
		
		System.out.println(name.replace('y', 'z'));//replaces first inserted char with another 
		
		System.out.println("lowercase: " + name.toLowerCase());// converts all words to lowercase
		
		System.out.println("UPPERCASE " + name.toLowerCase());//converts all words to uppercase 
		
		System.out.println(name.startsWith("M"));//checks whether the string starts with the word or not
		
		System.out.println(name.endsWith("r"));// checks whether the string endswith the mentioned word or not
		
		System.out.println(name.substring(6,9));// gives inbetween values 
		
	}

}