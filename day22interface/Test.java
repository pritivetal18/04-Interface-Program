package day22interface;

public class Test {

	public static void main(String[] args) {
		
		// connnection con= new Oracle();
		//con.commit();
		//con.rollback();
      
		Connection c=new Mysql();
		c.commit();
		c.rollback();
		
		
		}

}
