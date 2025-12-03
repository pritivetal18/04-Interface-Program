package day34methodparameter;

import java.util.Arrays;
import java.util.List;

public class Test02 {

		public List<Student02>m1(){
			
			Student02 stu1=new Student02(101,"Parth");
			Student02 stu2=new Student02(102,"Prisha");
			Student02 stu3=new Student02(103,"Priya");
			Student02 stu4=new Student02(104,"Purva");
			Student02 stu5=new Student02(105,"Pankaj");
			
			List<Student02> al=Arrays.asList(stu1,stu2,stu3,stu4,stu5);
			return al;

		}
		
       public static void main(String[] args) {
    	   List<Student02> al=new Test02().m1();
    	   
    	   al.forEach(System.out::println);
		
	}
	}


