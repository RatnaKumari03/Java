package MethodOverriding;

class Rk1{
	public void sum() {
		System.out.println("Super class");
	}
}
class Bk1 extends Rk1{
	public void sum() {
		System.out.println("Sub class");
	}
}
public class MethodOverridingEx1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rk1 r1=new Bk1();
		r1.sum();
	}

}
