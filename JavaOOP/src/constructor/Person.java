package constructor;

public class Person {

	
	private String name;
	private String address;
	
	public Person() {
		System.out.println("this is default constructor ");
	}
	
	//person class using constructor not the setter method 
	
	
	public Person(String name , String address) {
		this.name = name;
		this.address=address;
		
	}
	
	public String getName() {
		return name ;
		
	}
	
	public String getAddress() {
		return address;
		
	}
}
