package com.Diego.Diego_Sergio.service;

import com.Diego.Diego_Sergio.model.Employee;
import com.Diego.Diego_Sergio.repository.EmployeeRepository;

import java.util.List;

public class EmployeeService {

    private EmployeeRepository repository =
            new EmployeeRepository();

    public void addEmployee(Employee e){
        repository.create(e);
    }

    public List<Employee> getAllEmployees(){
        return repository.findAll();
    }

    public void updateEmployee(Employee e){
        repository.update(e);
    }

    public void deleteEmployee(int id){
        repository.delete(id);
    }
}