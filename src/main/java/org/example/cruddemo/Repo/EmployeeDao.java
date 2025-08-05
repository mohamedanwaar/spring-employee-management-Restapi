package org.example.cruddemo.Repo;

import org.example.cruddemo.Entites.Employee;

import java.util.List;

public interface EmployeeDao {
    public List<Employee> findAll();
    public  Employee findById(int id);
    public Employee save(Employee employee);
    public  void deleteById(Employee employee);
}
