package set;

import java.util.ArrayDeque;
import java.util.Collection;

public class TestCollectionForEachLoop {
	
	public static void main(String[] args) {
		
		Collection c = new ArrayDeque();
		
		c.add(45);
		c.add("argentina");
		c.add('a');
		c.add(true);
		
		System.out.println(c.size());
		
		System.out.println(c);
		
		for (Object o : c) {
			System.out.println(o); }
			
		}
	}

