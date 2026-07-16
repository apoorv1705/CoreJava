package exception;

public class CheckedPropogation {

	public static void main(String[] args) {
		
		try {
			dad();
			
		} catch(Exception e ) {
			System.out.println("Exception: "+e.getMessage());
			}
			
		}
		
		public static void dad() throws Exception{
			mom();
		}
		
		public static void mom()throws Exception {
			son();
			
		}
		public static void son() throws Exception{
			throw new Exception("son makes a mistake");
			
			
		
		
	}
}
