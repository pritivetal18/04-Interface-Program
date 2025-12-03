package day2;

public class Circlepm {
	
	public void areaofcircle(int radius) {
		double pi=3.14;
		double areaofcircle=2*pi*radius;
		System.out.println("area of circle "+areaofcircle);
	}
	public static void main(String[] args) {
		
		Circlepm c1=new Circlepm();
		c1.areaofcircle(7);
		c1.areaofcircle(9);

	}

}
