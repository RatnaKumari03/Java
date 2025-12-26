package Interface;
@FunctionalInterface
interface Rk4{
	void sum();
}
class E implements Rk4{
	@Override
	public void sum() {
		System.out.println("Functional interface");
	}
}
public class FunctionalInterfaceEx4 {

	public static void main(String[] args) {
		Rk4 r4=new E();
		r4.sum();
	}

}
