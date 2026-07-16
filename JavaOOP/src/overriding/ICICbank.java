package overriding;
// child class
public class ICICbank  extends Bank{

	@Override
	public String getName() {
		return "HDFCbank";
	}
	
	@Override
	public double InterestRate() {
		return 13.69;
	}
}
