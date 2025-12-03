package day32Comparable;

public class Example5 implements Comparable<Example5>{
	
	public String brand;
	public String model;
	public int year;
	
	public Example5(String brand, String model, int year) {
		super();
		this.brand = brand;
		this.model = model;
		this.year = year;
	}

	@Override
	public String toString() {
		return "Example5 [brand=" + brand + ", model=" + model + ", year=" + year + "]";
	}

	@Override
	public int compareTo(Example5 ex) {
		
		return ex.year-this.year;
	}

}
