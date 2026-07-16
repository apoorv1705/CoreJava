package overriding;

public class TestShape {
public static void main(String[] args) {
	
	Circle c = new Circle();
	
	c.setColor("red");
	c.setBorderWidth(3);
	c.setRadius(4);
	
	System.out.println("color : "+ c.getColor());
	System.out.println("border width : "+ c.getBorderWidth());
	System.out.println("raidus: "+ c.getRadius());
	
}
}
