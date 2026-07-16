package polymorphysim;


public class TestBank {
public static void main(String[] args) {
	
	
	Bank[] banks = new Bank[3];
	
	banks[0] =new AxisBank(); 
	banks[1] = new HDFCBank();
	banks[2] = new ICICBank();
	
	homeLoanEnquiry(banks);
}

public static void homeLoanEnquiry(Bank[] banks) {
	for (int i = 0; i < banks.length; i++) {
		
		System.out.println(banks[i].getName());
		System.out.println("INTEREST RATE: "+banks[i].interestRate());
		System.out.println("-----------------");
	}
	
}
}
