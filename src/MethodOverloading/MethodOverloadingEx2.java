package MethodOverloading;

class Rk2{
	public void sum() {
		System.out.println("Non-parameterized");
	}
}
class Bk extends Rk2{
	public void sum(int a) {
		System.out.println(a);
	}
}
public class MethodOverloadingEx2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bk b=new Bk();
		b.sum();
		b.sum(20);
	}

}
