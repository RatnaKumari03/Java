package Exception;

import java.util.Scanner;

public class TryWithResources {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println(sc);
		try(sc) {
			System.out.println("Hi Rk");
		} catch (Exception e) {
			// TODO: handle exception
		}
		System.out.println(sc);
	}

}
