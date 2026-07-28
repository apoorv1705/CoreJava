package list;

import java.util.ArrayList;
import java.util.List;

public class RemoveDuplicate {

	public static void main(String[] args) {
		
		List<String> list1 = new ArrayList<>();
		
		list1.add("argentina ");
		list1.add("paris");
		list1.add("espanyol");
		list1.add("madrid");
		list1.add("bayern");
		
		List<String> list2 = new ArrayList<>();
		
		for (String str : list1) {
			
			if (!list2.contains(str)) {
				list2.add(str);
			}
		}
				
		System.out.println("list 1 : "+list1);
		System.out.println("list 2 : "+list2);
	}
}
