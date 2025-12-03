package Test;

public class Box {
	
	int length ;
	int width;
	
	public Box() {
		
	 length =0;
	 width=0;
	 System.out.println("This is Default Constructor");
	 
	}
	public Box(int length,int width) {
		
	this.length=length;
	this.width=width;
		
	}
	public void displayarea() {
		
		int area = length*width;
		
		System.out.println("Area="+area);
	}

}
