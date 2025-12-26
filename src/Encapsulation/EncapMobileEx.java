/*Create a Mobile class, Private: brand, price Use get & set to store and display values*/

package Encapsulation;

class Mobile{
	private String brand;
	private int price;
	public String getBrand() {
		return brand;
	}
	public int getPrice() {
		return price;
	}
	public void setBrand(String brand) {
		this.brand=brand;
	}
	public void setPrice(int price) {
		this.price=price;
	}
}
public class EncapMobileEx {

	public static void main(String[] args) {
		Mobile m=new Mobile();
		m.setBrand("Burberry");
		System.out.println("Brand is "+m.getBrand());
		m.setPrice(50000);
		System.out.println("Price is "+m.getPrice());

	}

}
