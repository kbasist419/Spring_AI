package com.mob.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mob.app.services.EmployeeService;



@RestController
public class HelloController
{
	
private final EmployeeService employeeService;

public HelloController(EmployeeService employeeService) {
    this.employeeService = employeeService;
}

    @GetMapping("/")
    public String home() {
        return "Hello Spring AI";
    }
    @GetMapping("/status")
    public String status() {
    	
        return "Applicationn is runung and up !!";
    }
    
    @GetMapping("/getAddress")
    public String getAddress() {
    	
		return employeeService.getEmployeeAddress();
	}
    
    @GetMapping("/getLocation")
    public String getLocation() {
    	
    	return employeeService.getLocation();
    }
}