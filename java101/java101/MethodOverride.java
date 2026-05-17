package java101;

class BankAccount {
    protected double balance;
    
    public BankAccount(double balance) {
        this.balance = balance;
    }
    
    public double getInterestRate() {
        return 0.02; 
    }
    
    public void displayInterest() {
        System.out.println("Interest rate: " + getInterestRate() * 100 + "%");
    }
}

class SavingsAccount extends BankAccount {
    public SavingsAccount(double balance) {
        super(balance);
    }
    
    @Override
    public double getInterestRate() {
        return 0.04; 
    }
}

class FixedDeposit extends BankAccount {
    public FixedDeposit(double balance) {
        super(balance);
    }
    
    @Override
    public double getInterestRate() {
        return 0.06; 
    }
}

class MethodOverride {
    public static void main(String[] args) {
        BankAccount[] accounts = {
            new SavingsAccount(10000),
            new FixedDeposit(50000),
            new BankAccount(20000)
        };
        
        for (BankAccount account : accounts) {
            account.displayInterest();
        }
    }
}
