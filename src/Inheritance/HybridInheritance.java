package Inheritance;

class RK{
	int a=30;
	RK(){
		System.out.println("Hybrid Inheritance");
	}
}

class Bk1 extends RK{
	Bk1(){
		System.out.println("Bk1 extends RK class");
	}
}

class Dk1 extends Bk1{
	Dk1(){
		System.out.println("Dk1 extends Bk1");
	}
}

class Ek1 extends Bk1{
	Ek1(){
		System.out.println("Ek1 also extends Bk1");
	}
}
public class HybridInheritance {

	public static void main(String[] args) {
		Bk1 b=new Bk1();
		System.out.println(b.a);
		
		Dk1 d=new Dk1();
		System.out.println(d.a);
		
		Ek1 e=new Ek1();
		System.out.println(e.a);
		
	}

}
