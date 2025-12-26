package Interface;
interface Rk8{
	void sum();
}
public class InnerClassAnonymousObjEx8 {

	public static void main(String[] args) {
		new Rk8() {
			@Override
			public void sum() {
				System.out.println("Anonymous object");
			}
		}.sum();
		
	}

}
