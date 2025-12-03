package day28throws;

public class Example3 {

		public static void pauseExecution() throws InterruptedException {
	        System.out.println("Sleeping for 2 seconds");
	        Thread.sleep(2000);  
	        System.out.println("Awake");
	    }

	    public static void main(String[] args) {
	        try {
	            pauseExecution();  
	        } 
	        catch (InterruptedException e) {
	            System.out.println("Caught InterruptedException:" +e.getMessage());
	        }
	    }

		
		}

	


