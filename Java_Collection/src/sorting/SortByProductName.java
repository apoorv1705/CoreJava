package sorting;

import java.util.Comparator;

public  class SortByProductName implements Comparator<Product> {

	@Override
	public int compare(Product o1, Product o2) {
		
		return o1.ProductName.compareTo(o2.ProductName);  //ascending 
	}
	
	

}
