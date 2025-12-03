package day28throw;

public class Exam10 {
	  private double balance;

    public void BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public void withdraw(double amount) throws Example10 {
        if (amount > balance) {
            throw new Example10("Transaction failed: Insufficient balance.");
        }
        else {
            balance -= amount;
            System.out.println("Withdrawal successful! Remaining balance: " + balance);
        }
    }

    public static void main(String[] args) {
        Example10 account = new Example10(500.0); 

        try {
            account.withdraw(700.0);  
        } catch (Example10 e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }
    }


}
