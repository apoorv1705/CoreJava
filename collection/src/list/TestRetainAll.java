package list;

import java.util.ArrayList;
import java.util.Collection;

public class TestRetainAll {
	
	public static void main(String[] args) {
		
Collection c1 = new ArrayList();
		
		c1.add(10);
		c1.add("Messi");
		c1.add("Ronaldo");
		c1.add(2.1);
		c1.add(true);
		c1.add('i');
		
		System.out.println(c1.size());
		System.out.println(c1);
		
		Collection c2 = new ArrayList();
		
		c2.add(69);
		c2.add("NEYMR");
		c2.add("mbappe");
		c2.add(79);
		
		System.out.println(c2);
		System.out.println(c2.size());
		
		System.out.println("-------------");
		
		c1.retainAll(c2);
		System.out.println(c1);

}
}