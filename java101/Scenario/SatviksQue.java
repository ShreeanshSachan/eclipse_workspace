package Scenario;

import java.util.ArrayList;

class Customer {

    private static int id = 100;

    private int customId;
    private String name;
    private String dob;

    public Customer(String name, String dob) {
        this.customId = id++;
        this.name = name;
        this.dob = dob;
    }

    public int idGetter() {
        return customId;
    }

    public String getDetails() {
        return "Customer ID : " + customId +
               "\nName : " + name +
               "\nDate of Birth : " + dob;
    }
}

class Account {

    private static int acc = 200;

    private int accno;
    private double balance;
    private Customer customer;

    public Account(Customer cust, double bal) {
        this.accno = acc++;         
        this.customer = cust;
        this.balance = bal;
    }

    public int accnoGetter() {
        return accno;
    }

    public double balanceGetter() {
        return balance;
    }

    public Customer custGetter() {
        return customer;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
        } 
        else {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
        } 
        else if (amount > balance) {
            System.out.println("Insufficient Balance");
        } 
        else {
            balance -= amount;
        }
    }

    public void displayAccount() {
        System.out.println(customer.getDetails());
        System.out.println("Account No : " + accno);
        System.out.println("Balance : " + balance);
    }
}



class Bank {

    private ArrayList<Account> accobj = new ArrayList<>();

    public Account openAcc(String name, String dob, double bal) {
        Customer cust = new Customer(name, dob);
        Account account = new Account(cust, bal);
        accobj.add(account);
        return account;
    }

    public Account findAcc(int account) {
        for (Account acc : accobj) {
            if (acc.accnoGetter()==account) {
                return acc;
            }
        }
        return null;
    }

    public void deleteAcc(int accno) {
        Account acc = findAcc(accno);
        if (acc!=null) {
            accobj.remove(acc);
            System.out.println("Account deleted");
        } 
        else {
            System.out.println("Account not found");
        }
    }

    public void displayAcc() {
        if (accobj.isEmpty()) {
            System.out.println("Empty list");
            return;
        }
        for (Account acc : accobj) {
            acc.displayAccount();
            System.out.println();
        }
    }
}


public class SatviksQue {

    public static void main(String[] args) {

        Bank bank = new Bank();

        Account acc1 = bank.openAcc("ABC", "21-01-2003", 10000);
        Account acc2 = bank.openAcc("DEF", "21-02-2002", 20000);

        acc1.deposit(5000);
        acc1.withdraw(3000);

        acc2.withdraw(25000);
        acc2.deposit(4000);

        System.out.println("Searching account : ");
        Account search = bank.findAcc(acc1.accnoGetter());
        if (search != null) {
            search.displayAccount();
        }

        System.out.println("\nAll accounts : ");
        bank.displayAcc();

        bank.deleteAcc(acc1.accnoGetter());

        System.out.println("\nAfter Deletion : ");
        bank.displayAcc();
    }
}
