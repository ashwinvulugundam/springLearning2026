package com.spring.employee.controller;

import com.spring.employee.model.Employee;
import com.spring.employee.service.EmployeeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/employees")
public class EmployeeController {
	

	private final com.spring.employee.service.EmployeeService employeeService;
	
	public EmployeeController(com.spring.employee.service.EmployeeService employeeService) {
		this.employeeService = employeeService;
	}
	
	@PostMapping
	public Employee createEmployee(@RequestBody Employee employee) {
		System.out.println("Creating employee: " + employee.getName());
		return employeeService.createEmployee(employee);
	}
	
	@GetMapping("/{empID}")
	public Employee getEmployeeById(@PathVariable long empID) {
		return employeeService.getEmployeeById(empID);
	}

}
