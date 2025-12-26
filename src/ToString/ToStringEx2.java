package ToString;

class Rk2{
	public String toString() {
		return getClass().getName()+"@"+Integer.toHexString(hashCode());
	}
}
public class ToStringEx2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rk2 r2=new Rk2();
		System.out.println(r2);
	}

}
