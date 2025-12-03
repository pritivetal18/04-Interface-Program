package day21override;

public class ToStringTest {

	public static void main(String[] args) {
		ToString t1=new ToString();
		t1.setRollno(1);
		t1.setName("aaa");
		
		ToString t2=new ToString();
		t2.setRollno(2);
		t2.setName("bb");
		
		//System.out.println("Rollno="+t1.Rollno() +"Name=" +t1.getName());
		//System.out.println("Rollno="+t2.Rollno() +"Name=" +t2.getName());
		
		System.out.println(t1);//toString()
        System.out.println(t2);//toString()		

	}

}
