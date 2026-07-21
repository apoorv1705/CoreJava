package list;

import java.util.Vector ;

//thread safe 
//slow perfomance

public class TestVector {

	public static void main(String[] args) {
		
		Vector v = new Vector();
		
		v.addElement("messi");
		v.addElement(62);
		
		
		System.out.println(v.elementAt(1));
		System.out.println(v.get(1));
		System.out.println(v);
		
	}
}
