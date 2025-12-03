package day9flowcontrol;

public class LogicalOperator {

	public static void main(String[] args) {
		
		System.out.println("Truth table for || operators");
		System.out.println(10>5||10>2);
        System.out.println(10>5||10>15);	
        System.out.println(10>15||10<15);
        System.out.println(10>15||10<2);
        System.out.println(10>5||10>15||10>2||10<15);
        
        System.out.println("Truth table for && operator ");
        System.out.println(10>5 && 10>2);
        System.out.println(10>5 && 10>15);
        System.out.println(10>15 && 10<15);
        System.out.println(10>15 && 10<2);
        System.out.println(10>5 && 10>15 && 10>2 && 10<15);
    
        

	}

}
