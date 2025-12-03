package javabasic;

public class Bank {
	
public void createAccount() {
	System.out.println("Account number");
}
public void deposite() {
	System.out.println("IFSC code");
}
public void withdraw() {
	System.out.println("Money Transfer");
	}
public void checkBalance() {
	System.out.println("High bank balance");
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Bank b=new Bank();
		b.createAccount();
		b.deposite();
		b.withdraw();
		b.checkBalance();

	}

}
