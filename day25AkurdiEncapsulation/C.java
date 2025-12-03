package day25AkurdiEncapsulation;
import com.cjc.karvenagar.*;
public class C extends A{
	A a=new A();
	public void m2() {
		System.out.println(a.x);
		C c=new C();
		System.out.println(c.x);
		System.out.println(x);
	}
	

}
