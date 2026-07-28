package set;

import java.util.HashSet;
import java.util.Set;



//set contains only unique elements 
//hashset contains only one null value 
//order of hashset is not defined 


public class TestHashSet {
	
	public static void main(String[] args) {
		
		Set s = new HashSet();
		
		s.add(null);
		s.add(null);
		s.add('a');
		s.add('b');
		s.add('e');
		s.add('c');
		s.add('e');
		
		System.out.println(s);
		
	}

}
