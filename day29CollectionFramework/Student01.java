package day29CollectionFramework;

import java.util.*;
import java.util.ArrayList;

public class Student01 {
	
	public List<Student>m1(){
		List<Student>s=new ArrayList<>();
		
		Student s1=new Student();
		s1.setRollno(01);
		s1.setName("PRITI");
		
		Student s2=new Student();
		s2.setRollno(02);
		s2.setName("MAHEK");
		
		s.add(s1);
		s.add(s2);
		return s;
		
	}
	public static void main(String[] args) {
		
		Student01 a=new Student01();
		List<Student>List=a.m1();
		
		for(Student stu:List) {
			System.out.println(stu.getRollno());
			System.out.println(stu.getName());
		}
		
		

	}

}
