package day30String;

public class Test2 {

	public static void main(String[] args) {
		
		String s1=new String("Priti@123");
		
		String s2=new String("Priti@123");
		
		String s3=new String("PRITI@123");
		
		boolean flag= s1.equals(s2);//it is used for content comparison(case also matter)// content same so we take boolean return
		
		System.out.println(flag);//true //password is same so output true
         
		System.out.println(s1.equals(s3));//false //content same but case different
	}

}
