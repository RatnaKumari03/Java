package Abstraction;

abstract class RK{
	abstract void sum();
	abstract void extract();
}
abstract class BK extends RK{} // if a sub-class is not overriding the super-class abstract method then it will also become abstract class 
class CK extends BK{
	@Override
	void sum() {
		System.out.println("sum method overrided");
	}
	void extract() {
		System.out.println("abstract method overrided");
	}
}
public class AbstractMethodEx2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RK rk=new CK();
		rk.sum();
		rk.extract();
		
	}

}
