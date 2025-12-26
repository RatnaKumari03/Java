/*Create a Person class, Private: name, age, city, Set values using setters, Print using getters*/

package Encapsulation;

class Person{
	private String name;
	private int age;
	private String city;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	
}
public class EncapPersonEx {

	public static void main(String[] args) {
		Person p=new Person();
		p.setName("Ratna");
		System.out.println("Name is "+p.getName());
		p.setAge(22);
		System.out.println("Age is "+p.getAge());
		p.setCity("Bangalore");
		System.out.println("City is "+p.getCity());
		
	}

}
