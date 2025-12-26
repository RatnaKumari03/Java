package Abstraction;

abstract class Rk2{
	Rk2(){
		System.out.println("Hi");
	}
}
class Bk2 extends Rk2{
	Bk2(){
		// defaultly super() is present
	}
}
public class AbstractConstructorEx1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bk2 b2=new Bk2();    //  by the help of sub-class constructor super class constructor is executed 
		//System.out.println(b2);
	}

}
