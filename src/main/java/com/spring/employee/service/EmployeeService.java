package com.spring.employee.service;

import org.springframework.stereotype.Service;
import com.spring.employee.model.Employee;
import java.util.*;

@Service
public class EmployeeService{
	
	
	private Map<Long, Employee> employeeMap = new HashMap<>();
	
	public Employee createEmployee(Employee employee) {
		employeeMap.put(employee.getEmpID(), employee);
		return employee;
	}
	
	public Employee getEmployeeById(long empID) {
		return employeeMap.get(empID);
	}

}
