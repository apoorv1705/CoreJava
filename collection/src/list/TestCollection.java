package list;

import java.util.Collection;
import java.util.ArrayList;

public class TestCollection {

	public static void main(String[] args) {
		
		Collection c = new ArrayList();   //object of collection can't be made as its a interface
		
		//collection can contain all types of elements into it (objects )
		
		c.add(10);
		c.add("Messi");
		c.add("Ronaldo");
		c.add(2.1);
		c.add(true);
		c.add('i');
		
		System.out.println(c);
		System.out.println(c.size()); //give size of the collection total elements from the collection
		
		for (Object o : c) {
			
			System.out.println(o);
			
		}
		System.out.println(c.size());
		System.out.println("----------------");
		System.out.println(c.contains("Messi"));
		System.out.println(c.contains("ronaldo"));
		System.out.println(c.contains(69));
		System.out.println("----------------");
		
		
		System.out.println(c.remove(2.1));//removes the value and gives true (if not present gives false)
		System.out.println(c.remove(69));//in here it'll give false 
		
		System.out.println(c.size());
		System.out.println(c);
	}
}
