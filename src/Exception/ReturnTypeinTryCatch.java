package Exception;
class rk1{
	public double division(int a,int b) {
		double c=0;
		try {
			System.out.println(12/0);
			c=a/b;
			return c;
		} catch (Exception e) {
			return c;
		}
	}
}
public class ReturnTypeinTryCatch {

	public static void main(String[] args) {
		rk1 r1=new rk1();
		System.out.println(r1.division(100, 12));

	}

}
