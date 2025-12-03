package Test;
public class Car {

		
		private int modelNumber;
		private float price;
		
		public Car(int modelNumber,float price) {
			
			this.modelNumber=modelNumber;
			this .price=price;
		}
		
		public void showdetails() {
			
			System.out.println("Model number ="+modelNumber);
			
			System.out.println("price="+price);
		}
		
		public static void main(String[] args) {
			
			Car c=new Car(454, 6500000);
			
			c.showdetails();
			
			
		}

}
