package Interface;
interface Shape{
	double calculateArea();
}
class Triangle implements Shape{
	double base;
	double height;
	public Triangle(double base,double height) {
		this.base=base;
		this.height=height;
	}
	public double calculateArea() {
		return 0.5*base*height;
	}
}
class Rectangle implements Shape{
	double length;
	double breadth;
	public Rectangle(double length,double breadth) {
		this.length=length;
		this.breadth=breadth;
	}
	public double calculateArea() {
		return length*breadth;
	}
}
public class InterfaceEx2 {

	public static void main(String[] args) {
		Triangle t=new Triangle(15, 10);
		Rectangle r=new Rectangle(12, 20);
		System.out.println("Triangle area is "+t.calculateArea());
		System.out.println("Rectangle area is "+r.calculateArea());

	}

}
