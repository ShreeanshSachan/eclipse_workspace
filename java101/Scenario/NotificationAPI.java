package Scenario;

class NotificationService{
	
	interface Listener{
		
		void onSuccess(String messageID);
		void onFailure(String error);
		
	}
	
	void sendNotification(String message , Listener listener) {
		
		if(message != null && !message.isEmpty()) {
			listener.onSuccess("MSG-101");
		}
		else {
			listener.onFailure("Message is invalid");
		}
		
	}
	
}

class EmailClient implements NotificationService.Listener{
	
	@Override
	public void onSuccess(String messageID) {
		System.out.println("Email sent Success. Message Id : "+messageID);
	}
	
	@Override
	public void onFailure(String error) {
		System.out.println("Email Failed. error : "+error);
	}
	
}

public class NotificationAPI {

	public static void main(String[] args) {
		
		NotificationService service = new NotificationService();
		NotificationService.Listener listener = new EmailClient();
		
		service.sendNotification("Hello World" , listener);
		
		service.sendNotification("", listener);
		
	}
	
}
