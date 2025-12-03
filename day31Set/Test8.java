package day31Set;
import java.util.LinkedHashSet;
import java.util.Set;

public class Test8 {

	public static void main(String[] args) {
		
		Set<Integer>pk=new LinkedHashSet<>();
		pk.add(20);
		pk.add(30);
		pk.add(30);
		pk.add(50);
		pk.add(60);
		
		System.out.println(pk);
		
		for(int x:pk) {
			System.out.println(x);
		}

	}

}
