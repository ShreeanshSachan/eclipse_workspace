package com.example.cruddemo.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.cruddemo.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@Repository
public class StudentDAOImpl implements StudentDAO{
	
	//define the field for entity manager
	private EntityManager entityManager;
	
	//inject entity manager using constructor injection
	@Autowired
	public StudentDAOImpl(EntityManager entityManager) {
		this.entityManager = entityManager;
	}
	
	//implement save method
	@Override
	@Transactional
	public void save(Student student) {
		entityManager.persist(student);
	}

	@Override
	public Student findById(Integer id) {
		Student obj = entityManager.find(Student.class, id);
		return obj;
	}

	@Override
	public List<Student> findStudentsByLastName(String lastname) {
		TypedQuery<Student> query = entityManager.createQuery("select s FROM Student s WHERE s.lastname = :data",Student.class);
		query.setParameter("data", lastname);
		List<Student> students = query.getResultList();
		return students;
	}

	@Override
	@Transactional
	public int update(String lastname) {
		int numRowsUpdated = entityManager.createQuery("UPDATE Student SET lastname =:lastname").setParameter("lastname", lastname).executeUpdate();
		return numRowsUpdated;
	}

	@Override
	@Transactional
	public int delete(String firstname) {
		int numRowsUpdated = entityManager.createQuery("DELETE FROM Student WHERE firstname = :data").setParameter("data", firstname).executeUpdate();
		return numRowsUpdated;
	}

	
	
	

}
