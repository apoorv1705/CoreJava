package encapsulation;

public class testAutomobile {
public static void main(String[] args) {
	
	
	Automobile a1 = new Automobile ();
	
	a1.setColor("nigg");
	a1.setSpeed(210);
	a1.setMake("machine built");
	a1.setGearup(5);
	
	System.out.println("color:" +a1.getColor());
	System.out.println("color:" +a1.getSpeed());
	System.out.println("color:" +a1.getMake());
	
	a1.Accelator(40);
	a1.changeGear(1);

}
}
