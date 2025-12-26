package Interface;
@FunctionalInterface
interface Rk6{
	void sum(int a);
}
class E6 implements Rk6{
	@Override
	public void sum(int a) {
		System.out.println("A value is "+a);
	}
}
public class FunctionalInterfaceEx6 {

	public static void main(String[] args) {
		Rk6 r6;
		r6=(a)->{
			System.out.println(a);
		};
		r6.sum(10);
		new E6().sum(0);
	}

}
