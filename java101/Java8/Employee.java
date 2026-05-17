package Java8;

public class Employee {

	private int id;
	private String Name;
	private int age;
	private String city;
	private String dept;
	private double salary;
	
	Employee(int id , String name , int age , String city , String dept , double salary){
		this.setId(id);
		this.setName(name);
		this.setAge(age);
		this.city = city;
		this.city = city;
		this.setDept(dept);
		this.setSalary(salary);
	}
	
	public String getCity() {
		
		return city;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getDept() {
		return dept;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}
	
	@Override
	public String toString() {
		return "ID : "+getId()+" Name : "+getName()+" Age : "+getAge()+" City : "+getCity()+" Department : "+getDept()+" Salary : "+getSalary();
		
	}
	
}
