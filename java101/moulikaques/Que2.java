package moulikaques;

class Employee{
	
	private String ID;
	private String name;
	protected double Salary;
	
	Employee(String ID, String name, double Salary){
		this.ID = ID;
		this.name = name;
		this.Salary = Salary;
	}
	
	public String getID() {
		return ID;
	}
	
	public String getName() {
		return name;
	}
		
	public double setSalary() {
		return Salary;
	}
	
	public void getDetails() {
		System.out.println("Empoyee ID : "+ID+"\nName : "+name+"\nSalary : "+Salary);
	}
}

class Manager extends Employee{
	
	protected double incentive;
	
	Manager(String ID, String name ,  double Salary , double incentive){
		super(ID,name,Salary);
		this.incentive = incentive;
	}
	
	@Override
	public double setSalary() {
		return Salary+incentive;
	}
	
	
	@Override
	public void getDetails() {
		System.out.println("Empoyee ID : "+getID()+"\nName : "+getName()+"\nSalary : "+setSalary());
		System.out.println("Salary Break-Up : \nBase Salary : "+Salary+"\nIncentive : "+incentive);
		System.out.println();
	}
	
}

class Labour extends Employee{
	
	protected double overtime;
	
	Labour(String ID, String name ,  double Salary , double overtime){
		super(ID,name,Salary);
		this.overtime = overtime;
	}
	
	@Override
	public double setSalary() {
		return Salary+overtime;
	}
	
	@Override
	public void getDetails() {
		System.out.println("Empoyee ID : "+getID()+"\nName : "+getName()+"\nSalary : "+setSalary());
		System.out.println("Salary Break-Up : \nBase Salary : "+Salary+"\nOverTime : "+overtime);
		System.out.println();
	}
	
}
public class Que2 {

	public static void main(String[] args) {
		
		Employee obj1 = new Manager("MAN001" , "Pancho Prasad" , 75000 , 45000);
		Employee obj2 = new Labour("LAB001" , "Gadha Swamy" , 35000 , 10000);
		Employee obj3 = new Labour("LAB002" , "Genda Swamy" , 32500 , 12500);
		
		obj1.getDetails();
		obj2.getDetails();
		obj3.getDetails();
	}
}
