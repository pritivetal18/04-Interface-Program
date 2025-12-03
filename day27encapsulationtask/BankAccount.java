package day27encapsulationtask;

public class BankAccount {
	
	private int accountNumber;
	private float balance;

	public int getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}

	public float getBalance() {
		return balance;
	}

	public void setBalance(float balance) {
		this.balance = balance;
	}
	
    public static void main(String[] args) {
		
    	BankAccount b=new BankAccount();
    	 b.setAccountNumber(123456789);
    	 b.setBalance(1000000.0f);
    	 
    System.out.println("AccountNumber="+(b.getAccountNumber()));
    System.out.println("Balance="+(b.getBalance()));
    	
	}
}
