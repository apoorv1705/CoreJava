package exception;

public class Account {
	

	private double balance;
	
	public double getBalance() {
		return balance;
	}
	
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	
	public void withdraw(double amount) {
		if (amount>this.balance) {
			throw new InsufficientBalanceException();
			
		} else {
				this.balance = this.balance - amount;
				
				System.out.println("WITHDRAWL SUCCESSFULL OF AMOUNT : "+amount);
				System.out.println("UPDATED BALANCE : "+balance);
		}
	}
	
	
	

}
