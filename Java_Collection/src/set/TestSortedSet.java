package set;

import java.util.SortedSet;
import java.util.TreeSet;

//sortedset sets value in ascending 
//does not contain null values 
//does not contain duplicate values 

public class TestSortedSet {

		public static void main(String[] args) {
			
			SortedSet s = new TreeSet();
			
			s.add('c');
			s.add('b');
			s.add('a');
			s.add('a');
			
			System.out.println(s);
		}
}
