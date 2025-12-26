package Interface;
interface Vehicle{
	void horn(String sound);
	default void steering() {}
}
class Car implements Vehicle{
	@Override
	public void horn(String sound) {
		System.out.println("Car sound is "+sound);
	}
	@Override
	public void steering() {
		System.out.println("This is car steering");
	}
}
class Bike implements Vehicle{
	@Override
	public void horn(String sound) {
		System.out.println("Bike sound is "+sound);
	}
}
public class InterfaceEx3 {

	public static void main(String[] args) {
		Vehicle c=new Car();
		Vehicle b=new Bike();
		c.horn("pee pee");
		c.steering();
		b.horn("pom pom");
	}

}
