package Inheritance;
class Rk{
	int a=30;
	Rk(){
		System.out.println("Single Inheritance");
	}
}
class Bk extends Rk{
	Bk(){
		System.out.println("Bk extends Rk");
	}
}
public class SingleInheritance {

	public static void main(String[] args) {
		Bk bk=new Bk();
		System.out.println(bk.a);
		//System.out.println(bk.a);

	}

}
