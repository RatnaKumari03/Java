package MethodOverriding;

class Rk2{
	public void sum() {
		System.out.println("Super Class");
	}
}
class Bk2 extends Rk2{
	@Override
	public void sum() {
		System.out.println("Sub Class");
	}
}
public class OverridingEx1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rk2 r=new Bk2();
		r.sum();
//		Bk2 b=(Bk2) r;
//		b.sum();
	}

}
