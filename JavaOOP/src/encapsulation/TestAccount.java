package encapsulation;

public class TestAccount {
public static void main(String[] args) {
	
	Account a1 = new Account ();
	
	a1.setNumber("98932328288");
	a1.setAccountType("current ");
	a1.setBalance(100.00);
	
	System.out.println("account number :" +a1.getNumber());
	System.out.println("account number :" +a1.getAccountTYPE());
	System.out.println("account number :" +a1.getBalance());
	
	a1.deposit(99);
	a1.withdrawl(199);
}
}
