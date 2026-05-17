package com.restproject1.crudproject1.DAO;

import com.restproject1.crudproject1.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeRepository implements EmployeeDAO{

    //define fields for entityManager
    EntityManager entityManager;

    //Constructor Injection
    @Autowired
    public EmployeeRepository(EntityManager entityManager){
        this.entityManager = entityManager;
    }

    @Override
    public List<Employee> findAll() {

        //create the query
        TypedQuery<Employee> query = entityManager.createQuery("from Employee" , Employee.class);

        //execute query and get result list
        List<Employee> emplist = query.getResultList();

        return emplist;
    }

    @Override
    public Employee findEmpById(int id) {

        TypedQuery<Employee> query = entityManager.createQuery("from Employee WHERE id = :data" , Employee.class);

        query.setParameter("data",id);

        Employee obj = query.getSingleResultOrNull();

        return obj;
    }

    @Override
    public Employee saveEmp(Employee obj) {

        Employee emp = entityManager.merge(obj);
        return emp;
    }

    @Override
    public void deleteEmp(int id) {
        Employee obj = entityManager.find(Employee.class,id);
        entityManager.remove(obj);
    }
}
