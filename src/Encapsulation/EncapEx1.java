package Encapsulation;

class Rk{
	private boolean accept;
	public void setAccept(boolean accept) {
		this.accept=accept;
	}
	public boolean getAccept() {
		return accept;
	}
}
public class EncapEx1 {

	public static void main(String[] args) {
		Rk r=new Rk();
		r.setAccept(true);
		System.out.println(r.getAccept());

	}

}
