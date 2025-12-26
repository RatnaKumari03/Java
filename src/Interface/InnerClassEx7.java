package Interface;
interface Rk7{
	void sum();
}
public class InnerClassEx7 {

	public static void main(String[] args) {
		Rk7 r7=new Rk7() {
			@Override
			public void sum() {
				System.out.println("Inner class method");
			}
		};
		r7.sum();

	}

}
