package Super;

class Rk3{
	public Rk3(int a) {  // parameterized constructor
		System.out.println("A value "+a);
	}
}

class Bk3 extends Rk3{
	Bk3(){
		super(19);
	}
}
public class SuperEx4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bk3 bk=new Bk3();
		

	}

}
