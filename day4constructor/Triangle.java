package day4constructor;

public class Triangle  {
	double b;
	double h;
	
	public Triangle(int b,int h) {
		this.b=b;
		this.h=h;
	}
     public void area() {
    	 double j=0.5*b*h;
    	 System.out.println(j);
    	 
     }
	public static void main(String[] args) {
		Triangle t=new Triangle(5,7);
		t.area();
		
		Triangle t1=new Triangle(8,4);
		t1.area();
		

	}

}
