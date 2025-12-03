package day27encapsulationtask;

public class Account {
	
	private int accountNumber;
	private String accountHolder;
	private double balance;
	
	public int getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getAccountHolder() {
		return accountHolder;
	}
	public void setAccountHolder(String accountHolder) {
		this.accountHolder = accountHolder;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(float balance) {
		this.balance = balance;
	}
	
	public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
        }
	}
    public void withdraw(double amount) {
        if (amount > 0 && this.balance >= amount) {
            this.balance -= amount;
        }

        }
    public static void main(String[] args) {
		Account a=new Account();
		a.setAccountNumber(123456789);
		a.setAccountHolder("xyz");
		a.setBalance(2000000.0f);
		
		a.deposit(4127.8d);
		a.withdraw(1239.9d);
		
		System.out.println("Deposite="+a.getAccountNumber());
		System.out.println("Withdraw="+a.getAccountHolder());
		System.out.println("Balance="+a.getBalance());
	}
    
    

}
