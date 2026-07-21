package constructor;

public class Sum {

	public Sum() {
		System.out.println("default constructor");
	}
	
	
	public Sum(int i , int j ) {
		System.out.println(1+j);
	}
	
	
	public Sum(int i , int j , int y) {
		System.out.println(i+y+j);
	}
}
