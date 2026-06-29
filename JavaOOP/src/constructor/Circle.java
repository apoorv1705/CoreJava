package constructor;

public class Circle extends Shape{
	
	private int radius;
	
	public Circle() { //same name for every constructor as of class name // only diff params
		}
	
	public Circle(int radius , String color , int borderWidth) {
		this.radius = radius;
		this.color = color;
		this.borderWidth = borderWidth;
		
		System.out.println(this.radius);
		System.out.println(this.color);
		System.out.println(this.borderWidth);
		
}

}