package list;

import java.util.Stack;


public class TestStack {
	
	public static void main(String[] args) {
		
		Stack s = new Stack();
		
		for (char i = 'a'; i <= 'z'; i++) {
			s.push(i);  //adds element into the stack
				
		}
		
		System.out.println(s);
		System.out.println(s.peek());//prints last element
		System.out.println(s);
		System.out.println(s.pop());// removes  last element 
		System.out.println(s);
		
		
	}

}
