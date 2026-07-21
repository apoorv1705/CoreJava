package inheritance;
import java.text.SimpleDateFormat;
import java.text.ParseException;   
import java.util.Date;

public class TestPerson {
public static void main(String[] args)  throws ParseException   {
	
	SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yy");
	
	
	Bussinessman b = new Bussinessman();
	b.setName("messi");
	b.setAddress("argentina");
	b.setDob(sdf.parse("12/12/2004"));
	b.setIncome(10000);
	System.out.println("name : "+b.getName());
	System.out.println("name : "+b.getAddress());
	System.out.println("name : "+b.getDob());
	System.out.println("name : "+b.getIncome());
	
	
	Doctor d = new Doctor() ;
	
	d.setName("ronaldo");
	d.setAddress("portugal");
	d.setDob(sdf.parse("12/12/2005"));
	
	System.out.println("name : "+d.getName());
	System.out.println("name : "+d.getAddress());
	System.out.println("name : "+d.getDob());
	
	Student s = new Student();
	s.setName("mbappe");
	s.setAddress("psg");
	s.setDob(sdf.parse("12/12/2008"));
	
	System.out.println("name : "+d.getName());
	System.out.println("name : "+d.getAddress());
	System.out.println("name : "+d.getDob());
	}
}
