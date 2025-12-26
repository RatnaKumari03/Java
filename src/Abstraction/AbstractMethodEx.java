package Abstraction;

abstract class Rk{
	public abstract void sum();   // if the method is abstract then we have to add abstract keyword before class
}
class Bk extends Rk{
	@Override    // sub-class will override that abstract method
	public void sum() {
		System.out.println("Abstract method overrided");
	}
}
public class AbstractMethodEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rk r=new Bk();
		r.sum();
	}

}
