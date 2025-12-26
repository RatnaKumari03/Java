package MethodOverloading;

class Rk3{
	public void sum() {
		System.out.println("No parameters");
	}
	public void sum(int a) {
		System.out.println("one parameter "+a);
	}
	public void sum(int a,int b) {
		System.out.println("two parameters "+a+" "+b);
	}
}
public class MethodOverloadingEx3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rk3 r3=new Rk3();
		r3.sum();
		r3.sum(10);
		r3.sum(10, 20);
	}

}
