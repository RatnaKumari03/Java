package Exception;

public class ExceptionEx2 {

	public static void main(String[] args) {
		try {
			int a[]= {1,2,3};
			String s=null;
			System.out.println(s.toUpperCase());
			System.out.println(a[-1]);
			System.out.println("Hi Rk");
		} catch (NullPointerException e) {
			System.out.println("Null pointer exception");
		}
		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Array index out of bounds exception");
		}
		catch (Exception e) {
			System.out.println("Exception Occurred");
		}
	}

}
