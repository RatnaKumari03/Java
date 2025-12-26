package Super;

import java.util.Scanner;

class Rk4{
	int age;
	String name;
	public Rk4(int age,String name) {
		this.age=age;
		this.name=name;
		System.out.println("Age "+age+" Name "+name);
	}
}
class Bk4 extends Rk4{
	Bk4(int a,String n){
		super(a,n);
	}
}
public class SuperEx5 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter age: ");
		int a=sc.nextInt();
		System.out.print("Enter name: ");
		String nm=sc.nextLine();
		nm=sc.nextLine();
		Bk4 bk=new Bk4(a,nm);
	}

}
