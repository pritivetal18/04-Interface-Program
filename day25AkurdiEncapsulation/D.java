package day25AkurdiEncapsulation;

public class D extends C{
	public void m3() {
		C c=new C();
		System.out.println(c.x);
		D d = new D();
		System.out.println(d.x);
	}

}
