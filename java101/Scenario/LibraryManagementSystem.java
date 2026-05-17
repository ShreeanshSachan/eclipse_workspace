package Scenario;

import java.util.ArrayList;

abstract class Media{
	
	String title;
	private int Id;
	boolean isAvail = true;
	
	Media(String title , int id){
		this.title = title;
		this.Id = id;
	}
	
	public String gettitle() {
		return title;
	}
	
	public int getId() {
		return Id;
	}
	
	public boolean getAvail() {
		return isAvail;
	}
	
	public void setAvail(boolean flag) {
		isAvail = flag;
	}
	
	public abstract int calcFine(int days);
	public abstract void displayDetails();
	
}

abstract class User{
	
	private int userId;
	private String name;
	int borrowLimit;
	protected ArrayList<Media> medobj;
	
	User(int userId , String name){
		this.userId = userId;
		this.name = name;
	}
	
	public int getUserId() {
		return userId;
	}
	
	public String getName() {
		return name;
	}
	
	public ArrayList<Media> getMedia(){
		return medobj;
	}

	public void borrowMedia(Media media) {
		if(media.getAvail() && (medobj.size() < borrowLimit)) {
			medobj.add(media);
			media.setAvail(false);
			System.out.println(getName() + " borrowed : "+media.gettitle());
		}
	}
	
	public void returnMedia(Media media) {
		if(medobj.remove(media)) {
			media.setAvail(true);
			System.out.println(media.gettitle() + " was returned by : "+getName());
		}
	}
}

class Book extends Media{
	
	Book(String name , int Id){
		super(name,Id);
	}
	
	@Override
	public int calcFine(int days) {
		return days*2;
	}
	
	@Override 
	public void displayDetails() {
		System.out.println("Book Title : "+title+"\nBook ID : "+getId());
	}
}

class Journal extends Media{
	
	Journal(String name , int Id){
		super(name,Id);
	}
	
	@Override
	public int calcFine(int days) {
		return days*3;
	}
	
	@Override
	public void displayDetails() {
		System.out.println("Journal Title : "+title+"\nJournal ID : "+getId());
	}
}

class Student extends User{
	
	Student(String name , int Id){
		super(Id,  name);
		super.borrowLimit = 3;
		
	}
	
}

class Faculty extends User{
	
	Faculty(int Id , String name){
		super(Id, name);
		super.borrowLimit = 10;
	}
}

class HelperClass{
	
	ArrayList<Media> medlist = new ArrayList<>();
	ArrayList<User> userList = new ArrayList<>();
	
	public void addMedia(Media media) {
		medlist.add(media);
	}
	
	public void addUser(User user) {
		userList.add(user);
	}
	
	public void processBorrow(User user , int Id) {
		for(Media media : medlist) {
			if((media.getId() == Id) && media.getAvail()) {
				if(user.getMedia().size() < user.borrowLimit) {
					user.borrowMedia(media);
				}
				else {
					System.out.println(user.getName()+" can not borrow more media");
				}
				return;
			}
		}
		System.out.println("Media : "+Id+" does not exist");
	}
	
	public void GenerateFinedetails(User user) {
		System.out.println("Generating Fine dues for "+user.getName()+"....");
		int totalFine = 0;
		int days = 10;
		for(Media media : user.getMedia()) {
			int x = media.calcFine(days);
			totalFine += x;
			System.out.println("Fined : "+x+" for Media : "+media.gettitle());
		}
		System.out.println("Total Fine to be payed : "+totalFine);
		
	}
	
}
public class LibraryManagementSystem {

	public static void main(String[] args) {

	    HelperClass helper = new HelperClass();

	    Media b1 = new Book("Effective Java", 101);
	    Media b2 = new Book("Java : The Complete Reference", 102);
	    Media j1 = new Journal("IEEE Transactions", 201);
	    Media j2 = new Journal("ACM Computing Surveys", 202);

	    helper.addMedia(b1);
	    helper.addMedia(b2);
	    helper.addMedia(j1);
	    helper.addMedia(j2);

	    User s1 = new Student("Pancho", 1);
	    User f1 = new Faculty(2, "Dr. Sharma");

	    s1.medobj = new ArrayList<>();
	    f1.medobj = new ArrayList<>();

	    helper.addUser(s1);
	    helper.addUser(f1);

	    helper.processBorrow(s1, 101);
	    helper.processBorrow(s1, 102);
	    helper.processBorrow(s1, 201);
	    helper.processBorrow(s1, 202); 

	    helper.processBorrow(f1, 202);

	    System.out.println("\nStudent borrowed media:");
	    for (Media m : s1.getMedia()) {
	        m.displayDetails();
	    }

	    System.out.println("\nFaculty borrowed nedia:");
	    for (Media m : f1.getMedia()) {
	        m.displayDetails();
	    }

	    s1.returnMedia(b1);

	    helper.processBorrow(s1, 202);

	    System.out.println();
	    helper.GenerateFinedetails(s1);
	    System.out.println();
	    helper.GenerateFinedetails(f1);
	}

}
