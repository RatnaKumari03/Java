package ToString;

class Rk{
	int a;
	String s;
	public String toString() {
		return "Rk[a: "+a+" s: "+s+"]";
	}
}
public class ToStringEx1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rk r=new Rk();
		r.a=10;
		r.s="Ratna";
		System.out.println(r);
	}

}
