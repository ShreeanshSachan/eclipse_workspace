package com.springrest.springrestdemo.rest;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springrest.springrestdemo.entity.Student;

import jakarta.annotation.PostConstruct;

@RestController
@RequestMapping("/api")
public class StudentRestController {
	
	private List<Student> li = new ArrayList<>();
	
	@PostConstruct
	public void loadData() {
		
		li.add(new Student(1,"Adithyan","Nambiar",true));
		li.add(new Student(2,"Anwin","Dilip",false));
		li.add(new Student(3,"Krishna","Kumar",true));
		li.add(new Student(4,"Raj","Prasad",false));
		
	}
	
	
	@GetMapping("/students")
	public List<Student> getStudents(){
		
		return li;
		
	}
	
	@GetMapping("/students/{id}")
	public Student getStudentById(@PathVariable int id) {

		for(Student obj : li) {
			if(obj.getId() == id) {
				return obj;
			}
		}
		
		return null;

	}
	
	@GetMapping("/students/{index}")
	public Student getStudentByIndex(@PathVariable int index) {
		
		if(li.size() < index || index < 0) {
			throw new StudentRequestException("Index "+index+" is out of bounds");
		}
		return li.get(index);
	}

}
