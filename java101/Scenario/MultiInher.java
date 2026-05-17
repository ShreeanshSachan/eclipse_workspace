package Scenario;

class Employee{
	private String name;
	private int employeeId;
	
	Employee(String name , int emplId){
		this.name = name;
		this.employeeId = emplId;
	}
	
	String get_details() {
		return name+" "+employeeId;
	}
}

class PermanentEmployee extends Employee{
	private double BasicSlry;
	
	PermanentEmployee(String name , int empId , double BasicSlry){
		super(name , empId);
		this.BasicSlry = BasicSlry;
	}
	
	double calculateSalary() {
		return BasicSlry;
	}
	
}

class Manager extends PermanentEmployee{
	private double allowance;
	
	Manager(String name , int empId , double BasicSlry , double allowance){
		super(name,empId,BasicSlry);
		this.allowance = allowance;
	}
	
	@Override
	double calculateSalary() {
		return super.calculateSalary() + allowance;
	}
	
}

public class MultiInher {

	public static void main(String[] args) {
		Manager man1 = new Manager("Pancho" , 123 , 100000.0 , 10000.0);
		
		System.out.println("Manager details : "+man1.get_details() + "\nTotal Salary : "+man1.calculateSalary());
		
	}
}
