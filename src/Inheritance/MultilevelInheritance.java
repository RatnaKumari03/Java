package Inheritance;

class Pk{
	int a=30;
	Pk(){
		System.out.println("Multilevel Inheritance");
	}
}
class Qk extends Pk{
	String s="Qk extends Pk";
}
class Ck extends Qk{
	String s1="Ck extends Qk";
}

public class MultilevelInheritance {

	public static void main(String[] args) {
		Ck ck=new Ck();
		System.out.println(ck.a);
		System.out.println(ck.s);
		System.out.println(ck.s1);
	}

}
