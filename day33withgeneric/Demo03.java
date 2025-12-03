package day33withgeneric;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Demo03 {

	public static void main(String[] args) {
		List<String>cricket=new ArrayList<>();
		cricket.add("Bat");
		cricket.add("Ball");
		cricket.add("stumps");
		cricket.add("helmet");
		
		List<String>badminton=new ArrayList<>();
		badminton.add("Net");
		badminton.add("Racket");
		badminton.add("shoes");
		badminton.add("cap");
		badminton.add("shuttle cock");
		
		List<List<String>>sports=new ArrayList<>();
		sports.add(cricket);
		sports.add(badminton);
		
		System.out.println(sports );
		
		//for(List<String> coach:sports) {
			
		//	for(String player:coach) {
			//	System.out.println(player); //enchanced for loop

			//}
	//	}
		Iterator <List<String>>itr=sports.iterator();//by using iterator
		while(itr.hasNext()) {
			List<String>coach=itr.next();
			
			Iterator<String>itr2=coach.iterator();
			while(itr2.hasNext()) {
				String player=itr2.next();
				System.out.println(player);
			}
		}
		//sports.forEach(coach->coach.forEach(player->System.out.println(player)));//lambda expression
		
		//sports.forEach(coach->coach.forEach(System.out::println));//reference method
		

	}

}
