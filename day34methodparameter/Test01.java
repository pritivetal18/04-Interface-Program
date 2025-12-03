package day34methodparameter;

import java.util.Arrays;
import java.util.List;

public class Test01 {
	
	public static List<Student01>m1(){
		
		Student01 stu1=new  Student01(1,"Priti");
		Student01 stu2=new Student01(2,"Mahi");
		Student01 stu3=new Student01(3,"Soham");
		Student01 stu4=new Student01(4,"Swara");

		List<Student01>list=Arrays.asList(stu1,stu2,stu3,stu4);
		return list;
	}

	public static void main(String[] args) {
		
		
		List<Student01>list = new Test01().m1();
		
		list.forEach(System.out::println);
	
		

	}

}
