package MethodOverriding;

class RK{
//	public void sum() {
//		System.out.println("downcasting");
//	}
}
class BK extends RK{
	public void sum() {
		System.out.println("downcasting");
	}
}
public class DownCastingEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Bk b=new Rk();  does not possible
		RK rk=new BK();
		BK b=(BK)rk;
		System.out.println(b);
		b.sum();
	}

}
