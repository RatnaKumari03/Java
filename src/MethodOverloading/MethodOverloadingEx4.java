package MethodOverloading;

class Rk4{
	public void sum(int a) {
		System.out.println("Super class method "+a);
	}
}
class Bk4 extends Rk4{
	public void sum() {
		System.out.println("Sub class method");
	}
}
public class MethodOverloadingEx4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bk4 b4=new Bk4();
		b4.sum();
		b4.sum(10);
	}

}
