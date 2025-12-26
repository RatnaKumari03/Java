package Exception;

public class Exceptionex1 {

	public static void main(String[] args) {
		try {
			int a[]= {1,2,3};
			System.out.println(a[-1]);
			System.out.println("Hi RK");
		} catch (Exception e) {
			System.out.println("I got an error");
		}

	}

}
