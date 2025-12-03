package day4constructor;

public class Circle {
	double r;
	double p=3.14d;
	
	public Circle(double r) {
		this.r=r;
	
	}
      public void areaofcircle() {
    	  double a=3.14d*r*p;
    	  System.out.println(a);
      }
	public static void main(String[] args) {
		Circle c=new Circle(5);
		
		c.areaofcircle();
		

	}

}
