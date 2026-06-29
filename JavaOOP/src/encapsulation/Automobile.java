package encapsulation;

public class Automobile {

	private String color;
	private int speed;
	private String make ;
	public final static int NO_OF_GEARS = 6; //finalized the no of gears to 6 because its the max gears on a bike
	private  int gearup;
	
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color =color;
	}
	
	
	public int getSpeed() {
		return speed;
	}
	public void setSpeed(int speed) {
		this.speed = speed;
	}
	
	public String getMake() {
		return make;
	}
	
	public void setMake(String make ) {
		this.make = make ;
	}
		
	
	public int getGearup() {
		return gearup;
	}
	
	public void setGearup(int gearup ) {
		this.gearup = gearup ;
	}
		
	
	public void Accelator (int accelator){
		if (speed>200) {
			System.out.println("max speed");
		}
		else {
			speed+=accelator;
			System.out.println(speed);
		}}
	
	public void changeGear(int gear) {
		if (gearup<NO_OF_GEARS) {
			gear+=gearup;
			System.out.println("gear upgraded to: "+gear);
		}
		else {
				System.out.println("no more gear left");
			}
			
		}
	}
	