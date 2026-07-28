package set;

import java.util.ArrayList;
import java.util.Collection;


public class TestCollectionMethod {
	
	public static void main(String[] args) {
		
		Collection c1 = new ArrayList();
		
		c1.add(68);
		c1.add("messi");
		c1.add('a');
		c1.add(true);
		
		System.out.println("size : "+ c1.size());
		System.out.println(c1);
		
		Collection c2 = new ArrayList();
		
		c2.add(69);
		c2.add("ronaldo");
		c2.add('b');
		c2.add(false);
		
		System.out.println("size : "+ c2.size());
		System.out.println(c2);
		
		System.out.println(c1.containsAll(c2));
		c1.addAll(c2);
		System.out.println(c1.containsAll(c2));
		
		System.out.println(c1.size());
		
		c1.removeAll(c2);//removes all thr elements of c2 from c1
		System.out.println(c1.size());
		
		
		
	}

}
