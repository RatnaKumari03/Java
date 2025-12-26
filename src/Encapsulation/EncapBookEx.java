/*Create a Book class, Private: title, author
Create getters & setters, In main(), set values and print them*/

package Encapsulation;

class Book{
	private String title;
	private String author;
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title=title;
	}
	
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author=author;
	}
}

public class EncapBookEx {

	public static void main(String[] args) {
		Book b=new Book();
		b.setTitle("ChikLit");
		b.setAuthor("Kadali");
		System.out.println("Title : "+b.getTitle());
		System.out.println("Author : "+b.getAuthor());
	}

}
