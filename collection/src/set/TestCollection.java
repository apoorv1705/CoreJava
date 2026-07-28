package set;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollection {
	
	public static void main(String[] args) {
		

	
	Collection c = new ArrayList();
	
	c.add(45);
	c.add("messsii");
	c.add(6.9);
	c.add('a');
	c.add(true);
	
	
	System.out.println("size : "+c.size());
	System.out.println("--------");
	System.out.println(c);
	
	System.out.println("45 is availabe : "+c.contains(45));
	System.out.println("a is available : "+c.contains('a'));
	
	c.remove('a');
	System.out.println(c);
	
	System.out.println("contains a : "+c.contains('a'));
	System.out.println("new size : "+c.size());
	
	c.clear();
	System.out.println("after deleting size of collection: "+c.size());
	
}
}