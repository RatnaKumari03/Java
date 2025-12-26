package Inheritance;

class Rk1{
	int a=10;
	Rk1(){
		System.out.println("Hierarchical Inheritance");
	}
}

class Pk1 extends Rk1{
	Pk1(){
		System.out.println("Pk1 extends Rk1");
	}
}

class Qk1 extends Rk1{
	Qk1(){
		System.out.println("Qk1 extends Rk1");
	}
}
public class HierarchicalInheritance {

	public static void main(String[] args) {
		Pk1 p=new Pk1();
		System.out.println(p.a);
		
		Qk1 q=new Qk1();
		System.out.println(q.a);
	}

}
