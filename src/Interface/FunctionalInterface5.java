package Interface;
@FunctionalInterface
interface Rk5{
	void sum();
}
class E5 implements Rk5{
	@Override
	public void sum() {
		System.out.println("Hi..");
	}
}
public class FunctionalInterface5 {

	public static void main(String[] args) {
		Rk5 r5;
		r5=()->{
			System.out.println("This is sum method");
			System.out.println("This is inside lambda method");
		};
		r5.sum();
		new E5().sum();
	}

}
