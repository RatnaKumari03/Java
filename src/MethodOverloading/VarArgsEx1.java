package MethodOverloading;

class Rk5{
	public void sum(int ...a) {
		System.out.println("Having one parameter "+a);
	}
}
public class VarArgsEx1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rk5 r5=new Rk5();
		r5.sum();
		r5.sum(10,20);
		r5.sum(10,20,30);
		//doesn't print values, to print them we have use for each
	}

}
