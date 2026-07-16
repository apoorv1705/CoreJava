package overriding;

public class HDFCbank  extends Bank{

	
	@Override
	public String getName() {
		return "HDFCbank";
	}
	
	@Override
	public double InterestRate() {
		return 12.22;
	}
}
