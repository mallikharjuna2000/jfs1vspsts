package com.codegnan.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.codegnan.entity.Employee;
import com.codegnan.service.EmployeeService;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;

	// List all employees
	@GetMapping
	public ModelAndView getAllEmployees() {
		ModelAndView mav = new ModelAndView("employee-list");
		mav.addObject("employees", employeeService.getAllEmployees());
		return mav;
	}

	@GetMapping("/new")
	public ModelAndView showCreateForm() {
		return new ModelAndView("add-employee-form");
	}

	@PostMapping
	public ModelAndView createEmployee(Employee employee) {
		employeeService.saveEmployee(employee);
		return new ModelAndView("redirect:/employees");
	}

	@GetMapping("{id}/edit")
	public ModelAndView showEditForm(@PathVariable Long id) {
		ModelAndView mav = new ModelAndView("edit-employee-form");
		mav.addObject("employee", employeeService.getEmployeeById(id));
		return mav;
	}

	@PostMapping("/{id}")
	public ModelAndView updateEmployee(@PathVariable Long id, Employee employee) {
		Employee existingEmployee = employeeService.getEmployeeById(id);
		existingEmployee.setName(employee.getName());
		existingEmployee.setSalary(employee.getSalary());
		existingEmployee.setDesignation(employee.getDesignation());
		employeeService.saveEmployee(existingEmployee);
		return new ModelAndView("redirect:/employees");
	}

	@GetMapping("/{id}/delete")
	public ModelAndView deleteEmployee(@PathVariable Long id) {
		employeeService.deleteEmployee(id);
		return new ModelAndView("redirect:/employees");
	}
}