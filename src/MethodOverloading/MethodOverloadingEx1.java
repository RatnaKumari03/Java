package MethodOverloading;
class Rk{
	public void sum() {
		System.out.println("Method Overloading no-parameterized");
	}
	public void sum(int a) {
		System.out.println("parameterized");
		System.out.println(a);
	}
}
public class MethodOverloadingEx1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rk r=new Rk();
		r.sum(10);
		r.sum();
	}

}
