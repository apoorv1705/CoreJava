package exception;

public class InsufficientBalanceException extends RuntimeException{
	
	public InsufficientBalanceException () {
		super("Insufficent balance in your accout");
	}

}
