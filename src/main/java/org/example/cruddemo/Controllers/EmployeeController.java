package org.example.cruddemo.Controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.example.cruddemo.Entites.Employee;
import org.example.cruddemo.Service.ImpEmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class EmployeeController {
    // This class will handle HTTP requests related to Employee operations
    // You can define endpoints for CRUD operations here, such as:
    // - GET /employees for retrieving all employees
    // - POST /employees for creating a new employee
    // - PUT /employees/{id} for updating an existing employee
    // - DELETE /employees/{id} for deleting an employee


    private final ImpEmployeeService employeeService;
    private final ImpEmployeeService impEmployeeService;
    private ObjectMapper objectMapper ;
    @Autowired
    public EmployeeController(ImpEmployeeService employeeService , ObjectMapper objectMapper, ImpEmployeeService impEmployeeService) {
        this.objectMapper = objectMapper;
        this.employeeService = employeeService;
        this.impEmployeeService = impEmployeeService;
    }

    // Example endpoint method:
     @GetMapping("/employee")
     public List<Employee> getAllEmployees() {

         return employeeService.findAll();
     }
     @GetMapping("/employee/{id}")
     public Employee getEmployeeById(@PathVariable int id) {
            return employeeService.findById(id);
        }

      @PostMapping("/employee")
      public Employee saveEmployee(@RequestBody Employee employee) {

          employee.setId(0); // Set ID to 0 to create a new employee
          return employeeService.save(employee);
     }

     @PutMapping("/employee")
    public Employee updateEmployee(@RequestBody Employee employee) {
        return employeeService.save(employee);
     }

     @PatchMapping("/employee/{id}")
     public Employee patchEmployee(@PathVariable int id, @RequestBody Map<String, Object> patchData) {
        ///  This method will handle partial updates to an employee
         /// GET the existing employee by ID
        Employee existingEmployee = employeeService.findById(id);
        if(patchData.containsKey("id")) {
            throw new IllegalArgumentException("ID cannot be updated");
        }
        ///  Apply the patch data to the existing employee
        Employee patchedEmployee = applyPatch(existingEmployee, patchData);
        ///  Save the patched employee
        return employeeService.save(patchedEmployee);

     }
     @DeleteMapping("/employee/{id}")
     public String deleteEmployee(@PathVariable int id) {
        impEmployeeService.delete(id);
        return "Deleted employee with ID: " + id;
     }

   ///  This method will apply the patch data to the existing employee
    private Employee applyPatch(Employee existingEmployee, Map<String, Object> patchData) {
        ///  This method will apply the patch data to the existing employee
        ///  Use Jackson's ObjectMapper to apply the patch

        ///  convert employee object to JSON object node
        ObjectNode existingEmployeeNode = objectMapper.convertValue(existingEmployee, ObjectNode.class);
        ///  convert patch data to JSON object node
        ObjectNode patchDataNode = objectMapper.convertValue(patchData, ObjectNode.class);
        /// merge the existing employee node with the patch data node
        ///  This will update the existing employee node with the patch data
        existingEmployeeNode.setAll(patchDataNode);
        ///  Convert the patched JSON object node back to Employee object
        return objectMapper.convertValue(existingEmployeeNode, Employee.class);

    }
}
