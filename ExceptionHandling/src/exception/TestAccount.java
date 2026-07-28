package exception;

public class TestAccount {
	
public static void main(String[] args) {
	
	Account a = new Account();
	
	a.setBalance(500);
	System.out.println("Balance : " + a.getBalance());
	
	a.withdraw(1000);
}

}
