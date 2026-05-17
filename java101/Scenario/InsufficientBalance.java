package Scenario;

class InsufficientbalanceExc extends Exception{

	InsufficientbalanceExc(String msg){
		super(msg);
	}
	
}

class BankAccount{
	
	String accno;
	double balance;
	
	BankAccount(String accno , double balance){
		this.accno = accno;
		this.balance = balance;
	}
	
	void withdraw(double amount) throws InsufficientbalanceExc{
		
		if(amount > balance) {
			throw new InsufficientbalanceExc("Insufficient balance....");
		}
		balance -= amount;
		System.out.println("Withdrawal successful: " + amount);
	}
	
}

public class InsufficientBalance {

	public static void main(String[] args) {
		
		BankAccount obj = new BankAccount("ABC123",10000);
		
		try {
			
			obj.withdraw(12000);
			
		}
		catch(InsufficientbalanceExc e) {
			
			System.out.println(e.getMessage());
			
		}
		
		System.out.println("Program continues");
	}
}
