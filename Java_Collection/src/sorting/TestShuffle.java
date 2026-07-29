package sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestShuffle {
	
	public static void main(String[] args) {
		
		List  list = new ArrayList();
		
		list.add('a');
		list.add('b');
		list.add('z');
		list.add('d');
		list.add('c');
		
		System.out.println("natural order list : "+list);
		
		System.out.println("------------");
		
		Collections.sort(list);
		
		System.out.println("sorted list : "+list);
		
		Collections.shuffle(list);
		
		System.out.println("shuffelled list : "+ list );  
		
	}
}
