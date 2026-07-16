package polymorphysim;

public class ICICBank extends Bank {
	
	@Override
	public String getName() {
		return "ICIC BANK";
	}
	@Override
	public double interestRate() {
		return 13.69;
	}

}
