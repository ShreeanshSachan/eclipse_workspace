package com.restproject1.crudproject1.controller;

import com.restproject1.crudproject1.entity.Employee;
import com.restproject1.crudproject1.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    private EmployeeService obj;

    private JsonMapper mapper;

    //injecting employee dao using constructor injection
    @Autowired
    public EmployeeController(EmployeeService obj, JsonMapper mapper){
        this.obj = obj;
        this.mapper = mapper;
    }

    // expose "/employees" and return all the employees
    @GetMapping("/employees")
    public List<Employee> findAll(){
        return obj.findAll();
    }

    @GetMapping("/employees/{id}")
    public Employee findEmpById(@PathVariable int id){
        Employee emp = obj.findEmployeeById(id);

        if(emp == null){
            throw new RuntimeException("Employee with id - "+id+" does not exist");
        }

        return emp;
    }

    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee emp){
        emp.setId(0);

        Employee newEmp = obj.SaveEmployee(emp);

        return newEmp;
    }

    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody Employee emp){

        Employee updatedEmp = obj.SaveEmployee(emp);

        return updatedEmp;
    }

    @DeleteMapping("/employees/{empId}")
    public void DeleteEmployee(@PathVariable int empId){

        obj.DeleteEmployee(empId);
    }

    @PatchMapping("/employees/{empId}")
    public Employee PatchEmployee(@PathVariable int empId , @RequestBody Map<String,Object> patch){

        Employee emp = obj.findEmployeeById(empId);

        //throw exception if object is null
        if(emp == null){
            throw new RuntimeException("Employee id not found - "+empId);
        }

        //throw exception if the request body contains "id" key
        if(patch.containsKey("id")){
            throw new RuntimeException("Employee Id is not allowed in request body - "+empId);
        }

        Employee patchedEmp = mapper.updateValue(emp,patch);

        Employee newEmp = obj.SaveEmployee(patchedEmp);

        return newEmp;
    }

}
