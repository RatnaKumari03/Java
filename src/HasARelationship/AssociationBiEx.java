package HasARelationship;

class Ratna1{
	public void create(Kumari k) {
		Kumari k1=k;
		System.out.println("Association Bi-directional");
	}
}
class Kumari1{
	public void create(Ratna r) {
		Ratna r1=r;
		System.out.println("Associaotion Bi-directional");
	}
}
public class AssociationBiEx {

	public static void main(String[] args) {
		Kumari1 k=new Kumari1();
		System.out.println(new Kumari1());
		Ratna1 r=new Ratna1();
		System.out.println(new Ratna1());

	}

}
