package com.codegnan.controller;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.model.Employee;
import com.codegnan.servce.EmployeeService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
public class EmployeeController {
	private EmployeeService service;

	@GetMapping("/employees")
	public Page<Employee> getEmployees(@RequestParam int pageNumber, @RequestParam int pageSize) {
		return service.getEmployees(pageNumber, pageSize);
	}
	// http://localhost:9097/employeessort?pageNumber=0&pageSize=3&fieldName=salary&direction=asc
	@GetMapping("/employeessort")
	public Page<Employee>getEmployeesSort(@RequestParam int pageNumber, 
			@RequestParam int pageSize,
			@RequestParam String fieldName,@RequestParam String direction){
		return service.getEmployeesSort(pageNumber, pageSize, fieldName, direction);
	}
}
