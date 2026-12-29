package classandobject;

class BankAccount{
	private double balance;
	public double getBalance(){
		return balance;
		
	}
	public void deposit(double amount) {
		if (amount>0) {
			balance=balance+amount;
			System.out.println("Amount deposited");
			}
		else {
			System.out.println("Amount not deposited");
		}
		
	}
	public void withdraw(double amount) {
		if(amount>0 && amount<=balance) {
			balance=balance-amount;
			System.out.println("Withdraw successful");
		}else {
			System.out.println("withdraw unsuccessful");
		}
		
	}
	
}
public class encapsulation {

	public static void main(String[] args) {
		BankAccount b=new BankAccount();
		b.deposit(1200);
		b.withdraw(600);
		

	}

}
