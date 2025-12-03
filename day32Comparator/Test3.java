package day32Comparator;

import java.util.Comparator;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Test3 {

	public static void main(String[] args) {
		
Scanner sc=new Scanner(System.in);
		
		Example3 emp1=new Example3("Vetal.p.s");
		Example3 emp2=new Example3("Gadekar.s.b");
		Example3 emp3=new Example3("David.k.p");
		Example3 emp4=new Example3("John.n.m");
		
	
		System.out.println("Enter 1 for author sort");
		
		int ch=sc.nextInt();
		
		Set<Example3>ex=null;
		
		if(ch==1) {
			ex=new TreeSet<>(Comparator.comparing(Example3 ::getAuthor));
		}
		ex.add(emp1);
		ex.add(emp2);
		ex.add(emp3);
		ex.add(emp4);
		
		for(Example3 s1:ex) {
			
			System.out.println(s1+"\n");
		}

	}

	}


