package Exception;

import java.util.Scanner;

public class ExceptionEx3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		//System.out.println(sc);
		try {
			System.out.println(10/0);
		} catch (Exception e) {
			System.out.println("Arithmetic exception");
		}
		finally {
			sc.close();
		}
		System.out.println(sc);
	}

}
