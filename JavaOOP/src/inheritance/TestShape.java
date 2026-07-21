package inheritance;

public class TestShape  {
public static void main(String[] args) {
	
	System.out.println("-----CIRCLE-----");
	
	Circle c = new Circle();
	c.setRadius(3);
	c.setColor("blue");
	c.setBorderWidth(1);
	
	System.out.println("radius" + c.getRadius());
	System.out.println("color :"+ c.getColor());
	System.out.println("borderwidth :"+ c.getBorderWidth());
	c.area();
	
	System.out.println("-----RECTANGLE-----");
	
	Rectangle r = new Rectangle ();
	r.setLength(4);
	r.setWidth(6);
	r.setBorderWidth(1);
	r.setColor("red");
	
	System.out.println("radius" + r.getLength());
	System.out.println("color :"+ r.getWidth());
	System.out.println("color :"+ r.getColor());
	System.out.println("borderwidth :"+ r.getBorderWidth());
	r.area();
	
	System.out.println("-----TRIANGLE-----");
	
	Triangle t = new Triangle ();
	t.setHeight(8);
	t.setBase(6);
	t.setBorderWidth(1);
	t.setColor("red");
	
	System.out.println("radius" + t.getHeight());
	System.out.println("color :"+ t.getBase());
	System.out.println("color :"+ t.getColor());
	System.out.println("borderwidth :"+ t.getBorderWidth());
	
	t.area();
	
}
}
