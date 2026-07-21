package list;

import java.util.Stack;


public class TestStack {
	
	public static void main(String[] args) {
		
		Stack s = new Stack();
		
		for (char i = 'a'; i <= 'z'; i++) {
			
			s.push(i);
			
			
			
			
		}
		
		System.out.println("stack : "+s);
		System.out.println(s.peek()); //gives last element 
		System.out.println("stack  : "+ s);
		System.out.println(s.pop());
		System.out.println("stack : "+ s);//removes last element 
		
	}

}
