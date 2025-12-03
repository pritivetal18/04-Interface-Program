package day18hirarchical;

public class Test {

	public static void main(String[] args) {
		Tree t=new Tree();
		t.water();
		t.soil();
		System.out.println( );
		
		Mango m=new Mango();
		m.water();
		m.fruit();
		m.soil();
		System.out.println( );
		
		RawMango r=new RawMango();
		r.water();
		r.soil();
		r.fruit();
		System.out.println( );
		
		Orange o=new Orange();
		o.water();
		o.soil();
		o.fruit();
		o.fertilizers();
		System.out.println( );
		
		Rose r1=new Rose();
		r1.flower();
		r1.leave();
		r1.water();
		r1.fruit();
		r1.soil();
		System.out.println( );
		
		Tree e=new Mango();
		e.water();
		e.soil();
		System.out.println( );
		
		Tree e1=new RawMango();
		e1.water();
		e1.soil();
		System.out.println( );
		
		Tree e2=new Lemon();
		e2.water();
		e2.soil();
		System.out.println( );
		
		Tree e3=new Rose();
		e3.water();
		e3.soil();
		//e3.fruit();
		//e3.flower();
		//e3.leave();
		System.out.println( );
		
		Mango m1=new RawMango();
		m1.water();
		m1.fruit();
		m1.soil();
		System.out.println( );
		
		Mango m2=new Rose();
		m2.water();
		m2.fruit();
		m2.soil();
		System.out.println( );
		
		Orange o1=new Lemon();
		o1.fruit();
		o1.fertilizers();
		o1.water();
		o1.soil();
		System.out.println( );
		
		Lemon l=new Lemon();
		l.water();
		l.soil();
		l.fruit();
		l.fertilizers();
		System.out.println( );
		
		Tree t2=new Orange();
		t2.water();
		t2.soil();
		System.out.println( );
		
		
		
		

	}

}
