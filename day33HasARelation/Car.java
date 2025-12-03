package day33HasARelation;

public class Car {

	  Engine eng;
	  
	  public void startCar() {
		  
		  boolean flag= eng.startEngine();
		  
		  if(flag) {
			  System.out.println("car is started");
		  }
		  else {
			  System.out.println("car is not started");
		  }
	 }
	  
	  }



