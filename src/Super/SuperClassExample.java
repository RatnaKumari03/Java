package Super;

import java.util.Scanner;

class Animal{
	String name;
	int age;
	public Animal(String n,int a) {
		this.name=n;
		this.age=a;
	}
}
class Example extends Animal{
	Example(String subn,int suba){
		super(subn,suba);
	}
	public void Print() {
		System.out.println("Name is "+name);
		System.out.println("Age is "+age);
	}
}
public class SuperClassExample {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name ");
		String na=sc.nextLine();
		System.out.println("Enter age ");
		int ag=sc.nextInt();
		Example ex=new Example(na,ag);
		ex.Print();
	}

}
