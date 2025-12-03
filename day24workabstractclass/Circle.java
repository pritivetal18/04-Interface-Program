package day24workabstractclass;

public abstract class Circle extends Shape {
	public double radius;
	
	public Circle(double radius) {
		this.radius=radius;
	}
	 public double calculateArea() {
		return Math.PI*radius*radius;	
	}
	 public double calculatePerimeter() {
		 return 2*Math.PI*radius;
	 }
	 

}
