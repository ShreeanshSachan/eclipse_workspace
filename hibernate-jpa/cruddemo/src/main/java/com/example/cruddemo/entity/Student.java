package com.example.cruddemo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "student")
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private int id;
	
	@Column(name = "first_name")
	private String firstname;
	
	@Column(name = "last_name")
	private String lastname;
	
	@Column(name = "email")
	private String email;
	
	public Student() {}
	
	public Student(String fname , String lname , String email) {
		this.firstname = fname;
		this.lastname = lname;
		this.email = email;
	}
	
	public int getId() {
		return id;
	}
	
	public void setId(int Id) {
		this.id = Id;
	}
	
	public String getFirstName() {
		return firstname;
	}
	
	public void setFirstName(String fname) {
		this.firstname = fname;
	}
	
	public String getLastName() {
		return lastname;
	}
	
	public void setLastName(String lname) {
		this.lastname = lname;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public String toString() {
		return "ID : "+id+"\nFirstName : "+firstname+"\nLastName : "+lastname+"\nEmail : "+email;
	}
}
