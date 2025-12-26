package Super;

import java.util.Scanner;

class Shape{
	int a;
	int b;
	public Shape(int a,int b) {
		this.a=a;
		this.b=b;
	}
}
class Rectangle extends Shape{
	Rectangle(int rl,int rb){
		super(rl,rb);
	}
	public void RectArea() {
		System.out.println("Area of Rectangle :"+(a*b));
	}
}
class Triangle extends Shape{
	Triangle(int tb,int th){
		super(tb,th);
	}
	public void TriArea() {
		System.out.println("Area of Triangle : "+(0.5*a*b));
	}
}
public class SuperClassExample1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a value ");
		int a=sc.nextInt();
		System.out.println("Enter b value ");
		int b=sc.nextInt();
		Rectangle r=new Rectangle(a,b);
		r.RectArea();
		Triangle t=new Triangle(a,b);
		t.TriArea();
	}

}
