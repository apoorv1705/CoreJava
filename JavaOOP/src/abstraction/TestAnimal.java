package abstraction;

public class TestAnimal {
public static void main(String[] args) {
	
	
	Animal a1 = new Dog();
	a1.say();
	
	Animal a2 = new Cat();
	a2.say();
	
	Animal a3 = new Tiger();
	a3.say();
}
}
