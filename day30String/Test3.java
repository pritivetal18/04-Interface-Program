package day30String;

public class Test3 {

	public static void main(String[] args) {
		
		String regEmail=new String("viratkohlircb@gmail.com");
		
		String logEmail=new String("VIRATkohliRCB@gmail.com");//content same but case different
        
	    boolean flag = regEmail.equalsIgnoreCase(logEmail); //used for content comparison(case does not matter)
	    
	    System.out.println(flag); //true
	}

}
