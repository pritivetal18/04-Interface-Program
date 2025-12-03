package day32Comparator;

import java.util.Comparator;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Test {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		Set<Student>st=null;
		
		System.out.println("---select---\n" +" 1 Rollno Sort \n" +"2 Name Sort \n");
		
		int ch=sc.nextInt();
		
		if(ch==1) {
			Comparator<Student>cr1=Comparator.comparingInt(Student ::getRollno);
			
			st=new TreeSet<>(cr1);
		}
		else if(ch==2) {
			Comparator <Student>cr2=Comparator.comparing(Student::getName);
			
			st=new TreeSet<>(cr2);
		}
		Student s1=new Student();
		     s1.setRollno(2);
		     s1.setName("ccc");
		     
		 Student s2=new Student();
		     s2.setRollno(3);
		     s2.setName("aaa");
		     
		 Student s3=new Student();
		     s3.setRollno(1);
		     s3.setName("bbb");
		     
		     st.add(s1);
		     st.add(s2);
		     st.add(s3);
		     
		     for(Student stu:st) {
		    	 System.out.println(stu.getRollno());
		    	 System.out.println(stu.getName());
		     }
		     

	}

}
