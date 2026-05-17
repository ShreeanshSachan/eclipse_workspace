package Scenario;

class Course{
	String courseName;
	String instructor;
	
	Course(String ... strings ){
		courseName = strings[0];
		instructor = strings[1];
	}
	
	String get_Details() {
		String arr = courseName +" "+ instructor;
		return arr;
	}
	
	int calculateFees() {
		return 5000;
	}
	
	int calculateFees(int duration) {
		return duration*5000;
	}
	
}

class CertifiedCourse extends Course{
	String certificateProvider;
	CertifiedCourse(String s,String ...strings ){
		super(strings);
		certificateProvider = s;
	}
	@Override
	String get_Details() {
		String s = super.get_Details() + " " + certificateProvider;
		return s;
	}
	
	int calculateFees(int duration , boolean exam) {
		if(exam) {
			return duration*500+2000;
		}
		return duration*500;
	}
	
}

public class inher_str_mo {

	public static void main(String[] args) {
		
		Course obj = new Course("DSA","Abdul Bari");
		CertifiedCourse occ = new CertifiedCourse("Udemy" , "DSA" , "Abdul Bari");
		String s = occ.get_Details();
		System.out.println("Course Details : "+s);
		
		System.out.println("Course Fees : "+obj.calculateFees());
		System.out.println("Course Fees : "+occ.calculateFees(3));
		System.out.println("Course Fees : "+occ.calculateFees(4,true));
		System.out.println("Course Fees : "+occ.calculateFees(2,false));
		
		
	}
}
