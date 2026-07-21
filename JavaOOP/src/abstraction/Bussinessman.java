package abstraction;

public class Bussinessman extends Person implements RichMan ,SocialWorker {

	@Override
	public void earnMoney() {
		System.out.println("Earns Money");
		
	}

	@Override
	public void donation() {
		System.out.println("Does Donation");
		
	}

	@Override
	public void party() {
		System.out.println("Party Harddddddd");
		
	}

	@Override
	public void helpToOthers() {
		System.out.println("Helps to others ");
		
	}

}
