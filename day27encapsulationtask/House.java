package day27encapsulationtask;

public class House {
	
	private String address;
	private int Numberofrooms;
	private double area;
	private double price;
	
	
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public int getNumberofrooms() {
		return Numberofrooms;
	}
	public void setNumberofrooms(int numberofrooms) {
		Numberofrooms = numberofrooms;
	}
	public double getArea() {
		return area;
	}
	public void setArea(double area) {
		this.area = area;
	}
	
	public double calculatePrice(double pricePerSquareMeter) {
        return this.area * pricePerSquareMeter;
    }
	public static void main(String[] args) {
		
		House h=new House();
		h.setAddress("Sayali complex,Akurdi");
		h.setNumberofrooms(5);
		h.setArea(135.0);
		
		double price=h.calculatePrice(2000);
		
		System.out.println("Address="+h.getAddress());
		System.out.println("Number of rooms="+h.getNumberofrooms());
		System.out.println("Area="+h.getArea());
		
		System.out.println("Price="+price);
	}
	
	


}
