package com.example.cruddemo.DAO;

import java.util.List;

import com.example.cruddemo.entity.Student;

public interface StudentDAO {
	
	void save(Student student);
	Student findById(Integer id);
	List<Student> findStudentsByLastName(String lastname);
	int update(String lastname);
	int delete(String firstname);
}
