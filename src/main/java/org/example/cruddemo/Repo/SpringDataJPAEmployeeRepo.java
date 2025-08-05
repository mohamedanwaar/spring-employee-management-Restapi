package org.example.cruddemo.Repo;

import org.example.cruddemo.Entites.Employee;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository

public interface SpringDataJPAEmployeeRepo extends JpaRepository<Employee, Integer> {

    /// No additional methods are needed as JpaRepository provides basic CRUD operations
    /// and query methods based on method names.
    /// You can define custom query methods here if needed, for example:
    public List<Employee> findAll() ;
    public Optional<Employee> findById(int id); /// // This method returns an Optional<Employee> to handle cases where the employee might not be found
    /// This is useful to avoid null checks and handle the absence of an employee more gracefully.
    public Employee save(Employee employee);
    public void deleteById(int id);
    ////Note: The save method is already provided by JpaRepository, so you can use it

}
