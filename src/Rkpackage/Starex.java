package Rkpackage;

public class Starex {

	public static void main(String[] args) {
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		int i=1;
		for(int k=1;k<=i-1;i--) {
			for(int j=1;j<=k;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}

	}

}
