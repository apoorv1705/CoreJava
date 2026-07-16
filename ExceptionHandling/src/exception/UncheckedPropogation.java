package exception;

public class UncheckedPropogation {
	
public static void main(String[] args) {
	

	try {
		dad();
		
	} catch (RuntimeException e) {
		System.out.println(e.getMessage());
	}
	
	
}

private static void dad() {
	// TODO Auto-generated method stub
	mom();
}

private static void mom() {
	// TODO Auto-generated method stub
	son();
}

private static void son() {	
	throw new RuntimeException("make a mistake ");
	
}
}