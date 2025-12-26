package Super;

class Rk1{
	public void sum() {
		System.out.println("This is Super class");
	}
}

class Bk1 extends Rk1{
	Bk1(){
		super.sum();
	}
	public void CallSuperMethod() {
		super.sum();
	}
}
public class SuperEx2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bk1 bk=new Bk1();
		//System.out.println(bk);
		bk.CallSuperMethod();

	}

}
