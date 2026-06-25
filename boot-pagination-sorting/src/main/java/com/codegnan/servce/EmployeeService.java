package com.codegnan.servce;

import org.springframework.data.domain.Page;

import com.codegnan.model.Employee;

public interface EmployeeService {
	public Page<Employee> getEmployees(int pageNumber, int pageSize);

	public Page<Employee> getEmployeesSort
	(int pageNumber, int pageSize, String fieldName, String direction);
}
