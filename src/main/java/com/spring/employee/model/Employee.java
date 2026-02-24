package com.spring.employee.model;

public class Employee {
	
	private long empID;
	private String name;
	private String department;
	
	public Employee() {
		
	}
	
	public Employee(long empID, String name, String department) {
		this.empID = empID;
		this.name = name;
		this.department = department;
	}

	public long getEmpID() {
		return empID;
	}

	public void setEmpID(long empID) {
		this.empID = empID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

}
