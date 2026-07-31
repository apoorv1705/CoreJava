package sorting;

public class Product {

	public String ProductName;
	public int price;
	public String ProductCategory;
	
	public Product(String pn,int pp, String pc)  {
		
		this.ProductName = pn;
		this.price = pp;
		this.ProductCategory = pc;
		
	}
	
	@Override //over rides object class
	
	public String toString(){ //creating to string class allows us tp get values without the getter method 
		return "product name : "+ProductName +"price : "+price + "Product Category : " +ProductCategory;
}
}