package iterator;


import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class TestIterator {
	
	public static void main(String[] args) {
		
		List l = new ArrayList();
		
		l.add("mango");
		l.add("banana");
		l.add("pineapple");
		l.add("apple");
		l.add("chikku");
		
		System.out.println("list "+l);
		System.out.println("--------------");
		
		Iterator it = l.iterator();
		
		//    l.add("mango");// throws ConcurrentModificationException 
		
		while (it.hasNext()) {
	//		it.remove();   //throws illegalStateException
			Object o = it.next();
			System.out.println(o);
			
			if (o.equals("mango")) {
				it.remove();
				
			}
		}
		System.out.println("------");
		
		System.out.println("list : "+l);
		
	}

}
