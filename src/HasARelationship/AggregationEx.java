package HasARelationship;

class R{}
class K{
	private R r;
	K(R r){
		this.r=r;
	}
}
public class AggregationEx {

	public static void main(String[] args) {
		R r=new R();
		K k=new K(r);

	}

}
