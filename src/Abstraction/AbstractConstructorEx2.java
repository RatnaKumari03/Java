package Abstraction;

 abstract class Rk3{
	 int a;
	Rk3(int a){
		this.a=a;
		System.out.println("A value is "+a);
	}
}
 class Bk3 extends Rk3{
	 Bk3(){
		 super(10);  // have to give value, otherwise error will come
	 }
 }
public class AbstractConstructorEx2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bk3 b3=new Bk3();
		//System.out.println(b3);
	}

}
