package day32Comparable;

public class Example3 implements Comparable<Example3>{
	
	private String title;
	private String author;
	private double price;
	

	public Example3(String title, String author, double price) {
		super();
		this.title = title;
		this.author = author;
		this.price = price;
	}
	@Override
	public String toString() {
		return "Example3 [title=" + title + ", author=" + author + ", price=" + price + "]";
	}

	@Override
	public int compareTo(Example3 ex) {
		
		return (int)(this.price-ex.price);
	}

}
