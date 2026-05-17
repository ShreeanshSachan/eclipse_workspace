package Java8;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class Demo {

	public static void main(String[] args) {
		
		List<Employee> al = new ArrayList<Employee>();
		
		al.add(new Employee(101,"Indhira",20,"Pune","Finance",20000));
		al.add(new Employee(102,"Irfan",24,"Chennai","IT",24000));
		al.add(new Employee(103,"Harini",22,"Pune","Sales",40000));
		al.add(new Employee(104,"Arun",22,"Hyderabad","IT",80000));
		al.add(new Employee(105,"Kartik",21,"Hyderabad","Finance",30000));
		al.add(new Employee(106,"Meera",25,"Pune","Finance",18000));
		al.add(new Employee(107,"Ravi",28,"Hyderabad","Sales",45000));
		al.add(new Employee(108,"Sneha",23,"Pune","IT",35000));
		al.add(new Employee(109,"Vikram",26,"Chennai","Sales",55000));
		al.add(new Employee(110,"Priya",27,"Hyderabad","Finance",42000));
		al.add(new Employee(111,"Anjali",24,"Pune","Sales",22000));
		al.add(new Employee(112,"Suresh",29,"Hyderabad","Sales",60000));
		
		al.stream().filter(o -> o.getCity() == "Pune").forEach(System.out::println);
		
		long x = al.stream().filter(o -> o.getDept() == "Sales").count();
		
		System.out.println(x);
		
		long y = al.stream().filter(o -> o.getSalary() < 50000).count();
		System.out.println("The No.of employees with salaries lesser than 50,000 : "+y);
		
		long z = al.stream().filter(o -> o.getCity().equals("Hyderabad") && o.getSalary() > 40000).count();
		System.out.println("Employees in Hyderabad with salaries more than 40,000 : "+z);
		
		long w = al.stream().filter(o -> o.getCity().equals("Pune") && o.getDept().equals("Finance") && o.getSalary() < 25000).count();
		System.out.println("Employee in Pune at Finance Department and salaries less than 25,000 : "+w);
		
		long v = al.stream().filter(o -> o.getDept().equals("Sales")).count();
		System.out.println("Employee is Sales Department : "+v);
		
		long u = al.stream().filter(o -> o.getCity().equals("Pune") && o.getDept().equals("Sales")).count();
		System.out.println("Employees in Pune and Sales Department is : "+u);
		
		OptionalDouble maxsal = al.stream().filter(o -> o.getCity().equals("Pune")).mapToDouble(Employee::getSalary).max();
		
		
		al.stream().filter(o -> o.getCity().equals("Pune")).sorted(Comparator.comparing(Employee::getSalary).reversed()).forEach(System.out::println);
		System.out.println();
		
		al.stream().filter(o -> o.getDept().equals("IT")).sorted(Comparator.comparing(Employee::getSalary)).forEach(System.out::println);
		

	}
}
