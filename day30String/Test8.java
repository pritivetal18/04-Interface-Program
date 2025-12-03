package day30String;

public class Test8 {

	public static void main(String[] args) {
		
		String s1=new String("complete  java  classes");
		
		System.out.println(s1);
		
		String[] str =s1.split(" ");//it will used to remove the spaces from string
		
		for (int i=0;i<str.length;i++) {
			
			System.out.println(str[i]);
		}

	}

}
