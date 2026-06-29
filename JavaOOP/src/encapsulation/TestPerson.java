package encapsulation;
import java.text.ParseException;
import java.text.SimpleDateFormat;


public class TestPerson {
	public static void main(String[] args) throws ParseException {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		
		Person p1 = new Person();
		
		
		p1.setName("Ram");
		p1.setDob(sdf.parse("2005-01-01"));
		p1.setAddress("new maninagar ahmedabad");
	
		
		
		System.out.println("name :  " + p1.getName());
		System.out.println("date of birth :" + p1.getDob());
		System.out.println("address : "+ p1.getAddress());
		System.out.println("your age is" + p1.getAge(p1.getDob()));
		
		
	}
}
