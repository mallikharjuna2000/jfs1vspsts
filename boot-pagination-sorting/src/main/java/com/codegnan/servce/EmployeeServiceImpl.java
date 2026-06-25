package com.codegnan.servce;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.codegnan.model.Employee;
import com.codegnan.repository.EmployeeRepository;

import lombok.AllArgsConstructor;
@AllArgsConstructor
@Service
public class EmployeeServiceImpl implements EmployeeService{
private EmployeeRepository repository;
	@Override
	public Page<Employee> getEmployees(int pageNumber, int pageSize) {
		PageRequest pageRequest=PageRequest.of(pageNumber, pageSize);
		return repository.findAll(pageRequest);
	}
	@Override
	public Page<Employee> getEmployeesSort(int pageNumber, int pageSize, String fieldName, String direction) {
		Sort sort=direction.equalsIgnoreCase("asc")?Sort.by(fieldName).ascending()
				:Sort.by(fieldName).descending();
		PageRequest pageRequest=PageRequest.of(pageNumber, pageSize,sort);
		return repository.findAll(pageRequest);
	}

}
