package set;

import java.util.SortedSet;
import java.util. TreeSet;

//Sorted set does not contain null elements 
//it is sorted in ascending order , null elements cannot be sorted it can give NULLPOINTEREXCEPTION


public class TestTreeSet {

	public static void main(String[] args) {
		
		SortedSet s = new TreeSet();
		
//		s.add(null);
		s.add('a');
		s.add('c');
		s.add('b');
		s.add('c');
		s.add('e');
		
		
		System.out.println(s);
	}
}
