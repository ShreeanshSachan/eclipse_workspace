package com.test;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.model.Employee;
import com.service.EmployeeService;
import com.repo.EmployeeRepo;

@ExtendWith(MockitoExtension.class)
public class EmployeeTest {
	
	@Mock
	EmployeeRepo repo;
	
	@InjectMocks
	EmployeeService service;
	
	@Test
	public void test1AddEmployee() {
		Employee emp = new Employee(101, "Alice", "alice@astratech.com", 50000.0);
		// When repo.addEmployeeToList is called with this employee, return 1
		when(repo.addEmployeeToList(emp)).thenReturn(1);
		
		int result = service.addEmployee(emp);
		assertEquals(1, result);
	}
	
	@Test
	public void test2DeleteEmployee() {
		Employee emp = new Employee(101, "Alice", "alice@astratech.com", 50000.0);
		
		service.deleteEmployee(emp);
		
		// Verify that the repo's delete method was actually called with the correct object
		verify(repo).deleteEmployeeFromList(emp);
	}
	
	@Test
	public void test3FetchEmployeeByEmployeeId() {
		Employee emp = new Employee(101, "Alice", "alice@astratech.com", 50000.0);
		when(repo.getEmployeeByEmployeeId(101)).thenReturn(emp);
		
		Employee result = service.fetchEmployeeById(101);
		assertEquals("Alice", result.getEmployeeName());
		assertEquals(101, result.getEmployeeId());
	}
	
	@Test
	public void test4FetchEmployeeByEmployeeIdWhenNull() {
		// Mock the repo to return null for an ID
		when(repo.getEmployeeByEmployeeId(999)).thenReturn(null);
		
		// The service requirement states it throws NullPointerException if the object is null
		assertThrows(NullPointerException.class, () -> {
			service.fetchEmployeeById(999);
		});
	}
	
	@Test
	public void test5FetchEmployee() {
		List<Employee> list = new ArrayList<>();
		list.add(new Employee(101, "Alice", "alice@astratech.com", 50000.0));
		
		when(repo.getEmployee()).thenReturn(list);
		
		List<Employee> result = service.fetchEmployee();
		assertEquals(1, result.size());
		assertEquals("Alice", result.get(0).getEmployeeName());
	}
}