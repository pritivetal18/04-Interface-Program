package day27encapsulationtask;

public class Circle {
	
	private static double calculatePerimeter;
	private static int radius;
	
	public void setRadius(int radius) {
		this.radius=radius;
	}
	public int getRadius() {
		return radius;
	}
	
	public static double calculateArea() {
	    return Math.PI * radius * radius;
	  }

	  public double calculatePerimeter() {
	    return 2 * Math.PI * radius;
	  }
	
	public static void main(String[] args) {
		
		Circle c=new Circle();
		
		c.setRadius(2);
		System.out.println("Radius="+c.getRadius());
		
		c.calculateArea();
		c.calculatePerimeter();
		
		System.out.println("CalculateArea="+calculateArea());
		System.out.println("CalculatePerimeter="+calculatePerimeter);
	}

	}


