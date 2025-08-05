package org.example.cruddemo.Service;

import org.example.cruddemo.Entites.Employee;

import java.util.List;

public interface EmployeeService {

    public List<Employee> findAll();
    public Employee findById(int id);
    public Employee save(Employee employee);
    public void delete(int id);

}
