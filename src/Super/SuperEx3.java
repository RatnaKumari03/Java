package Super;

class Rk2{
	Rk2(){
		System.out.println("Super Constructor");
	}
}
class Bk2 extends Rk2{
	// default constructor will be here and super will be present
}
public class SuperEx3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bk2 bk=new Bk2();

	}

}
