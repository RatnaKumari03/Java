package Super;

class Rk{
	int a=30;
}
class Bk extends Rk{
	Bk(){
		System.out.println(super.a);
	}
	public void access() {
		System.out.println(super.a);
	}
	int x=super.a;
}
public class SuperEx1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bk b=new Bk();
		System.out.println(b.a);
		//System.out.println(new Bk());
	}

}
