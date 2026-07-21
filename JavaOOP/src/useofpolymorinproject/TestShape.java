package useofpolymorinproject;

public class TestShape {

	public static void main(String[] args) {
		
		Shape s = new Rectangle ();
		
		Rectangle r = (Rectangle )s;
		
		r.setLength(5);
		r.setWidth(10);
		
		s.execute();
	}
}
