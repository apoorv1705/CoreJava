package enumerator;
import java.util.Enumeration;
import java.util.Vector;


public class TestEnumerator {

	public static void main(String[] args) {
		
		Vector v = new Vector();
		
		v.add("Mango");
		v.add("Orange");
		v.add("Apple");
		v.add("Banana");
		v.add("Watermelon");
		v.add("Chiku");
		
		System.out.println("v: " + v);
		
		Enumeration e = v.elements();
		
		v.add("Mango"); //no exception (fail safe )
		
		while (e.hasMoreElements()) {
			Object o = e.nextElement();
			System.out.println(o);
			
		}
		
			System.out.println("--------");

			System.out.println("v: " + v);
	
}
}