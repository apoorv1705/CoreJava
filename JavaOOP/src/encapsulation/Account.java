package encapsulation;


public class Account {
	
	private String number;
	private String accountType;
	private double balance;
	
	public String getNumber(){
		return number;
		
	}
	public void setNumber(String number ){
		this.number = number;
		
	}
	
	
	
	public String getAccountTYPE(){
		return accountType;
		
		
	}
	 public void setAccountType(String accountType){
			this.accountType = accountType;
	}
	 
	 
	
	public double getBalance (){
		return balance ;
	}
	public void setBalance(double balance){
		this.balance = balance;
		
	}
	
	public void deposit(int amount){
		balance = balance+amount;
		System.out.println("avaivale balance:"+balance);
	}
	
	public void withdrawl(int want){
		if (want <= balance) {
			balance = balance-want;
			System.out.println("transaction for the amount " +want +" has processed");
		}else {
				System.out.println("insufficient balance ");
			}
			
		}
	
}
