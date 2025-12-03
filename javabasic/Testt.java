package javabasic;

public class Testt {
	public void accountUse() {
		System.out.println("my account");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Testt t=new Testt();
		t.accountUse();
		
		Bank2 b2=new Bank2();
		b2.createAccount();
		b2.deposite();
		b2.withdraw();
		b2.checkBalance();
		
		
	
		

}
}
