package polymorphysim;

public class HDFCBank  extends Bank{
	
	@Override
	public String getName() {
		return "HDFC bank";
		
	}
	
	@Override
	public double interestRate() {
		return 12.66;
	}

}
