package org.example.cruddemo.Repo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.example.cruddemo.Entites.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class ImpEmpolyeesRepo implements EmployeeDao {

    // This class will implement the methods defined in EmployeeDao interface
    // For example, you can use JPA or Hibernate to interact with the database

    private final EntityManager entityManager;
    @Autowired
    public ImpEmpolyeesRepo(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Employee> findAll() {
        ///  create a TypedQuery to retrieve all Employee entities
        TypedQuery<Employee> query= entityManager.createQuery("from Employee e", Employee.class);
        /// Execute the query and return the result list
        // This will return a list of Employee objects from the database
        return query.getResultList();

    }

    @Override
    public Employee findById(int id) {
        return entityManager.find(Employee.class, id);
    }
    @Override
    public Employee save(Employee employee) {
        /// If the employee has an ID, it will update the existing record
        /// If the employee does not have an ID means id=0 , it will create a new record
        /// if the id is null(for Integer Weber Class), it will create a new record
        Employee savedEmployee = entityManager.merge(employee);
        return savedEmployee;
    }

    @Override
    public void deleteById(Employee employee) {
        entityManager.remove(employee);
    }


    // Additional methods for CRUD operations can be added here
}
