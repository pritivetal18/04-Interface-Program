package day10;

public class Triangle {
	public void checkTriangle() {
		
	}

	public static void main(String[] args) {
		int angle1=20;
		int angle2=70;
		int angle3=65;
		if(angle1>=0 && angle2>=0 && angle3>=0 &&(angle1+angle2+angle3==180)) {
			System.out.println(" traingle is valid  ");
			
		}
		else {
			System.out.println("triangle is not valid");
		}
	}

}
