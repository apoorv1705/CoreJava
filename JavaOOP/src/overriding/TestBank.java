package overriding;
//executable class

public class TestBank {
public static void main(String[] args) {
	
	Bank b1 = new AxisBank();
	
	System.out.println("bank name : "+b1.getName());
	System.out.println("interest rate :" +b1.InterestRate());
	
	System.out.println("---------------");
	
	Bank b2 = new HDFCbank() ;
	System.out.println("bank name:" +b2.getName());
	System.out.println("Intest rate :" + b2.InterestRate());
	
	System.out.println("---------------");
	
	Bank b3 = new ICICbank();
	System.out.println("bank name : "+b3.getName());
	System.out.println("Interest rate : "+b3.InterestRate() );
	
}
}
