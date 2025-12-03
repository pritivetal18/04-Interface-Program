package day28throw;


	public class Test {
		public void m1(int age)throws AgeInvalidException{
			System.out.println("m1-start");
			if(age<0)
				throw new AgeInvalidException("Age problem");
				System.out.println("m1-end");
		}

		public static void main(String[] args) {
			Test t=new Test();
			try {
				t.m1(-5);
			}
			catch(AgeInvalidException e) {
				System.out.println("catch-Block"+e.getMessage());
			}
			System.out.println("main-end");
			

		}

}
