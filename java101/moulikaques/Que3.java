package moulikaques;

abstract class Account{
	
	private String Accno;

	protected double Balance;
	
	Account(String a , double c){
		this.Accno = a;

		this.Balance = c;
	}
	
	public void getDetails() {
		System.out.println("Account Number : "+Accno);
		System.out.println("Balance : "+Balance);
	}
	
	public abstract double getBalance();
		
}

class CurrentAccount extends Account{
	
	protected double CashCredit;
	
	CurrentAccount(String a , double c , double d){
		super(a,c);
		this.CashCredit = d;
	}
	
	public double getBalance() {
		return Balance+CashCredit;
	}
	
}

class SavingsAccount extends Account{
	
	protected double FixedDeposit;
	
	SavingsAccount(String a ,double c , double d){
		super(a,c);
		this.FixedDeposit = d;
	}
	
	public double getBalance() {
		return Balance+FixedDeposit;
	}
}
public class Que3 {

	public static void main(String[] args) {
		
		Account[] accounts = {
				new SavingsAccount("SA001", 50000, 150000),
	            new SavingsAccount("SA002", 40000, 100000),
	            new CurrentAccount("CA001", 30000, 200000),
	            new CurrentAccount("CA002", 60000, 250000)
		};
		
		double totalMoney = 0;
		for(Account obj : accounts) {
			totalMoney += obj.getBalance();
		}
		
		System.out.println("The total money the bank has is : "+totalMoney);
	}
}
