package com.restproject1.crudproject1.DAO;

import com.restproject1.crudproject1.entity.Employee;
import java.util.List;

public interface EmployeeDAO  {

    List<Employee> findAll();
    Employee findEmpById(int id);
    Employee saveEmp(Employee obj);
    void deleteEmp(int id);
}
