package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Employee;
import com.example.demo.Repository.EmployeeRepository;

@Service
public class ServiceImplementation implements EmployeeService {
	
	@Autowired
	private EmployeeRepository empRepository;
	
	@Override
	public List<Employee> fetchAllEmployees() {
		return empRepository.findAll();
	}

	@Override
	public Employee createEmployee(Employee employee) {
		return empRepository.save(employee);
	}

	@Override
	public Employee fetchEmployeeById(int id) {
		return empRepository.findById(id).orElse(null);
	}

	@Override
	public String deleteEmployee(int id) {
		if (empRepository.existsById(id)) {
			empRepository.deleteById(id);
			return "Deletion Successful";
		}
		return "Employee with ID " + id + " not found!";
	}

	@Override
	public Employee updateEmployee(Employee employee) {
		Optional<Employee> existingEmployee = empRepository.findById(employee.getId());
		if (existingEmployee.isPresent()) {
			Employee updatedEmp = existingEmployee.get();
			updatedEmp.setName(employee.getName());
			updatedEmp.setPassword(employee.getPassword());
			updatedEmp.setSalary(employee.getSalary());
			updatedEmp.setAge(employee.getAge());
			return empRepository.save(updatedEmp);
		}
		return null; // Or throw an exception
	}
}
