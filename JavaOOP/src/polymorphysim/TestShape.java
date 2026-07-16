package polymorphysim;

public class TestShape {
public static void main(String[] args) {
	
	Shape[] shapes = new Shape[3];
	
	shapes[0] = new Circle();
	shapes[1] = new Rectangle();
	shapes[2] = new Triangle();
	
	Circle c = (Circle)shapes[0];
	c.setRadius(5);
	
	Rectangle r = (Rectangle)shapes[1];
	r.setLength(4);
	r.setWidth(6);
	
	Triangle t =(Triangle)shapes[2];
	t.setBase(4);
	t.setHeight(6);
	
	
	double totalArea= calcArea(shapes); {
		System.out.println("total area : "+ totalArea);
		
	}
	
}

public static double calcArea(Shape[] shapes) {
	double totalArea = 0.0;
	
	for (int i = 0; i < shapes.length; i++) {
		System.out.println(shapes[i].area()+ " : area of "+shapes[i]);
		
		totalArea = totalArea +shapes[i].area();		
	}
	return totalArea;
}
}
