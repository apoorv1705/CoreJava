package list;

import java.util.ArrayList;
import java.util.List;


//list can be duplicate 
//list always in natural order 
//list can contain multiple null values 

public class TestArraylist {
	
	public static void main(String[] args) {
		
		List l = new ArrayList();
		
		l.add(0,"mango");
		l.add(1,"pineapple");
		l.add(2,"apple");
		l.add(3,"banana");
		l.add("mango");
		l.add("watermelon");
		l.add(4,"chikku");
		
		System.out.println(l);
		System.out.println(l.get(4));
		System.out.println(l.get(5));
		
		System.out.println(" value on index no 1 :" +l.get(1));
		
		l.set(1, "guava");
		System.out.println(" value on index no 1  : " + l.get(1));
		
		System.out.println(l.indexOf("mango"));
		System.out.println(l.lastIndexOf("mango"));
		
		
		
	}

}
