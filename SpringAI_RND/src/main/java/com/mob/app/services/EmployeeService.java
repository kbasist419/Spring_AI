package com.mob.app.services;

import org.springframework.stereotype.Service;

@Service
public class EmployeeService
{

	public String getEmployeeDetails() {
		return "Employee details: John Doe, Age: 30, Department: IT";
	}
	public String getEmployeeSalary() {
		return "Employee salary: $5000";
	}
	
	public String getEmployeeAddress() {
		return "Employee address: 123, Main Street, City, Country";
	}
	
	public String getLocation() {
		return "Employee location: New York, USA";
	}
		
}
