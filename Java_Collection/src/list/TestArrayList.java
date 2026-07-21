package list;

import java.util.ArrayList;
import java.util.List;


//1. list can contain duplicate elements 
//2. list can contain multiple null values 
//3.order of list is natural order 


public class TestArrayList {
	
	public static void main(String[] args) {
		
		List list = new ArrayList();
		
		list.add(0,"ram");
		list.add(1,'a');
		list.add(2,29);
		list.add(3,true);
		list.add(4,45);
		list.add(5,"ram");
		list.add(6,"sita");
		
		
//		list.add("Ram");
//		list.add('a');
//		list.add(2.3);
//		list.add(true);
//		list.add(45);
//		list.add("Ram");
//		list.add("Ram");
		
		System.out.println("list : " +list);
		System.out.println(list.get(5)); // index out of bound error
		
		System.out.println(list.remove(6));
		System.out.println("list : "+list);
		
		System.out.println(list.set(0, "ravan"));
		System.out.println(list);
		
		System.out.println(list.indexOf("ram"));
		System.out.println(list.lastIndexOf("ram"));
		System.out.println(list.subList(1, 6)); 
	
		
	}

}
