package set;

import java.util.HashSet;
import java.util.Set;

//set contains only unique values 
//set contains only a single null value 
//order of the hash set is not defined 


public class TestHashSet {
	
	public static void main(String[] args) {
		
		Set s = new HashSet();
		
		s.add(null);
		s.add("messi");
		s.add('s');
		s.add('d');
		s.add('s');
		s.add(null);
		s.add('a');
		s.add('e');
		s.add('w');
		
		System.out.println("set : "+s);
			
		
	}

}
