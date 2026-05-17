package collections;

import java.util.*;

class SavingsAccount{

	private double balance;
	private String acc_ID;
	private String accHolderName;
	private boolean isSavingsAcc;
	
	SavingsAccount(double balance , String acc_ID , String accHolderName , boolean isSavingsAcc){
		this.balance = balance;
		this.acc_ID = acc_ID;
		this.accHolderName = accHolderName;
		this.isSavingsAcc = isSavingsAcc;
	}
	
	public void setBalance(double x) {
		balance = x;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public void setAcc_ID(String x) {
		acc_ID = x;
	}
	
	public String getAcc_ID() {
		return acc_ID;
	}
	
	public void setAccHolderName(String x) {
		accHolderName = x;
	}
	
	public String getAccHolderName() {
		return accHolderName;
	}
	
	public void setIsSavingsAcc(boolean x) {
		isSavingsAcc = x;
	}
	
	public boolean getIsSavingsAcc() {
		return isSavingsAcc;
	}
	
	public void withdraw(double amount) {
		if(amount > balance) {
			System.out.println("Insufficient Balance\n");
			return;
		}
		
		balance -= amount;
		System.out.println("Withdrew : "+amount);
		System.out.println("Current Balance : "+balance);
		System.out.println();
		
	}
	
	public void deposit(double amount) {
		balance += amount;
		System.out.println("Deposited : "+amount);
		System.out.println("Current Balance : "+balance);
		System.out.println();
	}
	
}

class BankAccountList{
	
	PriorityQueue<SavingsAccount> pq = new PriorityQueue<>((a1,a2) -> a1.getAcc_ID().compareTo(a2.getAcc_ID()));
	
	public void addAccounts(SavingsAccount obj) {
		
		if(obj.getIsSavingsAcc() == true) {
			pq.add(obj);
			System.out.println("Savings Account with account No. "+obj.getAcc_ID()+" added\n");
			return;
		}
		
		System.out.println("The Account is not a Savings Account and will not be added to the list\n");
	}
	
	public void removeAccount(SavingsAccount obj) {
		if(pq.contains(obj)) {
			pq.remove(obj);
			System.out.println("Removed Savings Account "+obj.getAcc_ID()+" from the list\n");
			return;
		}
		System.out.println("The Savings Account is not in the list\n");
	}
	
	public void displayAccounts() {
		
		System.out.println("Displaying the Accounts.....\n");
		
		for(SavingsAccount obj : pq) {
			System.out.println("Account Number : "+obj.getAcc_ID());
			System.out.println("Account Holder Name : "+obj.getAccHolderName());
			System.out.println("Current Balance : "+obj.getBalance());
			System.out.println();
		}
	}
	
}

public class Question9 {

	public static void main(String[] args) {
		BankAccountList bank = new BankAccountList();

        SavingsAccount a1 = new SavingsAccount(5000, "ACC103", "Rahul", true);
        SavingsAccount a2 = new SavingsAccount(12000, "ACC101", "Ankit", true);

        SavingsAccount a3 = new SavingsAccount(8000, "ACC105", "Priya", true);

        SavingsAccount a4 = new SavingsAccount(20000, "ACC102", "Rohit", false); 

        bank.addAccounts(a1);
        bank.addAccounts(a2);
        bank.addAccounts(a3);
        bank.addAccounts(a4); 

        bank.displayAccounts();

        a1.deposit(2000);
        a2.withdraw(3000);

        bank.removeAccount(a2);

        bank.displayAccounts();
		
	}
}
