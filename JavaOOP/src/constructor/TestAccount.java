package constructor;

public class TestAccount {
public static void main(String[] args) {
	
	Account a = new Account();
	
	Account a1 = new Account("12345678", "savings ", 5000.00);
	
	System.out.println("account no : " + a1.getNumber()) ;
	System.out.println(" account type : " +a1.getAccountType());
	System.out.println("balance : "+ a1.getNumber());
	
}
}
