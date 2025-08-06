package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.Entity.Employee;
import com.example.demo.Service.EmployeeService;

@Controller  // Use @Controller instead of @RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    // Fetch all employees and display in Thymeleaf template
    
    //HTML forms only support GET and POST methods. That's why only @GetMapping and @PostMapping work directly in your Spring Boot app.
    @GetMapping("/")
    public String getAllEmployees(Model model) {
        List<Employee> empList = service.fetchAllEmployees();
        model.addAttribute("employees", empList);
        return "fetch";  // Returns fetch.html (Thymeleaf template)
    }

    // Display the form for creating a new employee
    @GetMapping("/create")
    public String showCreateEmployeeForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "create-employee"; // Returns create-employee.html (Thymeleaf template)
    }

    // Create an employee (Post request)
    @PostMapping("/postemp")
    public String postEmployee(Employee employee, Model model) {
        service.createEmployee(employee);
        return "redirect:/employee/"; // Redirect to the list of employees
    }

    // Fetch employee by ID
    @GetMapping("/{id}")
    public String fetchEmployeeById(@PathVariable int id, Model model) {
        Employee emp = service.fetchEmployeeById(id);
        model.addAttribute("employee", emp);
        return "fetch-id"; // Returns fetch-id.html (Thymeleaf template)
    }

    // Display the update employee form
    @GetMapping("/edit/{id}")
    public String showEditEmployeeForm(@PathVariable int id, Model model) {
        Employee emp = service.fetchEmployeeById(id);
        model.addAttribute("employee", emp);
        return "edit-employee"; // Returns edit-employee.html (Thymeleaf template)
    }

    // Update employee (PUT request) Html Forms doesnt support Delete request
    @PostMapping("/updateemp/{id}")
    public String updateEmployee(@PathVariable int id, Employee employee, Model model) {
        employee.setId(id);
        service.updateEmployee(employee);
        return "redirect:/employee/"; 
    }

    // Delete employee by ID
    @PostMapping("/delete/{id}") //Html Forms doesnt support Put request
    public String deleteEmployee(@PathVariable int id) {
        service.deleteEmployee(id);
        return "redirect:/employee/"; // Redirect to employee list after deletion
    }
}
