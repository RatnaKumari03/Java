package HasARelationship;

class Ratna{
	Ratna(){
		System.out.println("Association Unidirectional");
	}
}
class Kumari{
	public void create(Ratna r) {
		Ratna r1=r;
	}
}
public class AssociationEx {

	public static void main(String[] args) {
		Ratna r=new Ratna();
//		System.out.println(r);
		System.out.println(new Ratna());

	}

}
