package org.example.cruddemo.Service;

import org.example.cruddemo.Entites.Employee;
import org.example.cruddemo.ExcptionHandling.EmployeeExption;
import org.example.cruddemo.Repo.ImpEmpolyeesRepo;
import org.example.cruddemo.Repo.SpringDataJPAEmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ImpEmployeeService implements EmployeeService {

    ImpEmpolyeesRepo impEmpolyeesRepo; /// This is the old repository implementation, not used in this class
    // If you want to use the old repository, you can inject it here
    SpringDataJPAEmployeeRepo springDataJPAEmployeeRepo;
    // Constructor injection for the repository

    public ImpEmployeeService() {
    }

    @Autowired
    public ImpEmployeeService( SpringDataJPAEmployeeRepo springDataJPAEmployeeRepo)
    {

        this.springDataJPAEmployeeRepo = springDataJPAEmployeeRepo;

    }
    // Method to get all employees
    @Override
    public List<Employee> findAll() {
        return springDataJPAEmployeeRepo.findAll();
    }

    @Override
    public Employee findById(int id) {
        if(id <= 0) {
            throw new IllegalArgumentException("Invalid employee ID: " + id);
        }

        Employee employee = springDataJPAEmployeeRepo.findById(id).orElseThrow(() -> new EmployeeExption("Employee not found with ID: " + id));

//        if (employee == null) {
//            throw new EmployeeExption("Employee not found with ID: " + id);
//        }
        return employee;
    }
    @Override
    @Transactional
    public Employee save(Employee employee) {

        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }
        if (employee.getFirstName() == null ||employee.getFirstName().isEmpty()) {
            throw new IllegalArgumentException("First name cannot be null or empty");
        }
        if (employee.getLastName() == null || employee.getLastName().isEmpty()) {
            throw new IllegalArgumentException("Last name cannot be null or empty");
        }

        return springDataJPAEmployeeRepo.save(employee);

    }

    @Override
    @Transactional
    public void delete(int id ) {
//        Employee employee = springDataJPAEmployeeRepo.findById(id); /// Check if the employee exists and throw an exception if not
        springDataJPAEmployeeRepo.deleteById(id);
    }
}
