package day2;

public class Trianglepm {
	
	public void areaoftriangle(int b,int h) {
		double d=0.5;
		double areaoftriangle =d*b*h;
		System.out.println("area of triangle = "+areaoftriangle);
	}
	public static void main(String[] args) {
		Trianglepm t1=new Trianglepm();
		t1.areaoftriangle(2, 3);
		t1.areaoftriangle(8, 5);

	}

}
