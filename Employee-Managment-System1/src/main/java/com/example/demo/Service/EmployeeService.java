package com.example.demo.Service;

import java.util.List;
import com.example.demo.Entity.Employee;

public interface EmployeeService {		
	public List<Employee> fetchAllEmployees();
	public Employee createEmployee(Employee employee);
	public Employee fetchEmployeeById(int id);
	public String deleteEmployee(int id);
	public Employee updateEmployee(Employee employee);
}
