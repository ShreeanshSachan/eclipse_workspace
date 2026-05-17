package com.example.cruddemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.cruddemo.DAO.StudentDAO;
import com.example.cruddemo.entity.Student;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}
	
	@Bean
	public CommandLineRunner CommandLineRunner(StudentDAO obj) {
		return runner -> {
			DeleteStudents(obj);
		};
	}

	private void DeleteStudents(StudentDAO obj) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the First Name to delete : ");
		String fname = sc.nextLine();
		
		System.out.println("Deleting record with first name "+fname);
		int x = obj.delete(fname);
		
		if(x != 0) {
			System.out.println("No.of rows deleted "+x);
		}
		else {
			System.out.println("No rows deleted");
		}
		
	}

	private void UpdateStudents(StudentDAO obj) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the lastName to SET : ");
		String lastname = sc.nextLine();
		
		int x = obj.update(lastname);
		
		if(x != 0)
			System.out.println(x + " rows updated");
		else
			System.out.println("No rows Updated");
	}

	private void retrieveStudentByLastName(StudentDAO obj) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Last Name : ");
		String lastname = sc.nextLine();
		
		List<Student> list = obj.findStudentsByLastName(lastname);
		
		System.out.println("Students with the Last Name : "+lastname);
		for(Student student : list) {
			System.out.println(student);
		}
		
		sc.close();
	}

	private void retrieveStudent(StudentDAO obj) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the ID : ");
		Integer id = sc.nextInt();
		
		Student student = obj.findById(id);
		System.out.println("Student with ID "+id+" is : ");
		System.out.println(student);
		
		sc.close();
		
	}

	private void createMultipleStudents(StudentDAO obj) {
		System.out.println("Creating new Student Object ......");
		Student student1 = new Student("Arnav", "Sachan","sachanarnav22@gmail.com");
		Student student2 = new Student("Artee" , "Singh","singhartee19@gmail.com");
		Student student3 = new Student("Kuldeep",null,"kuldeep30@gmail.com");
		
		System.out.println("Saving 3 Sudent Objects ......");
		obj.save(student1);
		obj.save(student2);
		obj.save(student3);
		
		System.out.println("Getting ID of Student 1 : "+student1.getId());
		System.out.println("Getting ID of Student 2 : "+student2.getId());
		System.out.println("Getting ID of Student 3 : "+student3.getId());
		
	}

	private void createStudent(StudentDAO obj) {
		
		//create Student object
		System.out.println("Creating new Student Object ......");
		Student student = new Student("Shreeansh", "Sachan","sachanshreeansh26@gmail.com");
		
		//save student object
		System.out.println("Saving Student Object ..... ");
		obj.save(student);
		
		//display ID of saved student
		System.out.println("Student saved. Generated Student ID : "+student.getId());
	}
}
