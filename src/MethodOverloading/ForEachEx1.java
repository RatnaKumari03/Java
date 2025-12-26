package MethodOverloading;

class Rk6{
	public void sum(int ...a) {
		System.out.println("var args");
		for(int x:a) {
			System.out.println(x);
		}
	}
}
public class ForEachEx1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rk6 r6=new Rk6();
		r6.sum();
		r6.sum(10);
		r6.sum(10,20,30);
	}

}
