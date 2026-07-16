package constructor;

public class TestPerson {
	
	public static void main(String[] args) {
		
		Person p1 = new Person("ram" , "ahmedabad");
		
		System.out.println("name : "+p1.getName());
		System.out.println("address : "+ p1.getAddress());
		
		Person p2 = new Person("messi","rozaro");
		
		System.out.println("name : "+p2.getName());
		System.out.println("address : "+ p2.getAddress());
		
	}

}
