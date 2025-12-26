package Abstraction;

abstract class Rk1{}
class Bk1 extends Rk1{}
public class AbstractionEx1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Rk1 r1=new Rk1();  // can't create object for abstract class 
		Bk1 b1=new Bk1();
	}

}
