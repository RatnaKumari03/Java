package Exception;
class Rk{
	public void sum() {
		System.out.println(10/0);
	}
	public void callSum() {
		new Rk().sum();
	}
}
public class ExceptionPropagation {

	public static void main(String[] args) {
		new Rk().callSum();

	}

}
