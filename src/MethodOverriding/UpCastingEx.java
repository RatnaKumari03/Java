package MethodOverriding;

class Rk{
	public void sum() {
		System.out.println("Upcasting");
	}
}
class Bk extends Rk{
//	public void sum() {
//		System.out.println("Upcasting");
//	}
}
public class UpCastingEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rk r=new Bk();
		//new Bk().sum();
		r.sum();
	}

}
