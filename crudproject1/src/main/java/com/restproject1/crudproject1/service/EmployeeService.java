package com.restproject1.crudproject1.service;

import com.restproject1.crudproject1.DAO.EmployeeDAO;
import com.restproject1.crudproject1.entity.Employee;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class EmployeeService {

    private EmployeeDAO obj;

    public EmployeeService(EmployeeDAO obj){
        this.obj = obj;
    }

    public List<Employee> findAll(){
        return obj.findAll();
    }

    public Employee findEmployeeById(int id){
        return obj.findEmpById(id);
    }

    @Transactional
    public Employee SaveEmployee(Employee employee){
        return obj.saveEmp(employee);
    }

    @Transactional
    public void DeleteEmployee(int id){
        obj.deleteEmp(id);
    }
}

//when using JpaRespository<T,R> there is no need to use @Transactional