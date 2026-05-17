package Scenario;

interface Payment {
	
	void pay(double amount);

}

class CreditCardPayment implements Payment{
	
	private String cardNo;
	
	CreditCardPayment(String cardNo){
		this.cardNo = cardNo;
	}
	
	public void pay(double amount) {
		System.out.println("Amount to be credited : "+amount +" from "+cardNo);
	}
	
}

class UpiPayment implements Payment{
	
	private String UPIid;
	
	UpiPayment(String UPIid){
		this.UPIid = UPIid;
	}
	
	public void pay(double amount) {
		System.out.println(amount+" credited from UPIid "+UPIid);
	}
	
}

public class PaymentProcessingSystem {

	public static void main(String[] args) {
		
		Payment ccp = new CreditCardPayment("ABC123DEF456");
		ccp.pay(10000);
		Payment upi = new UpiPayment("XYZABC0987");
		upi.pay(5000);
	}
	
}
