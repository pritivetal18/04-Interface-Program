package day34methodparameter;

import java.util.Arrays;
import java.util.List;

public class Test {

	public static void main(String[] args) {
		
		Student stu=new Student(1,"John");
		Student stu1=new Student(2,"David");
		Student stu2=new Student(3,"Jerry");
		Student stu3=new Student(4,"Mahi");
		
		List<Student>list=Arrays.asList(stu,stu1,stu2,stu3);
		
		System.out.println(list);


	}

}
