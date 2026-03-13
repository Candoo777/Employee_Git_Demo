package com.example.demo.controller;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.exceptions.EmployeeNotFound;
import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/employees") // http://localhost:1234/employees
@AllArgsConstructor
public class EmployeeController {

	
	EmployeeService service;

	@GetMapping("/message")
	public String getMessage() {
		return "its dinner time!!!";
	}

	@PostMapping("/save")
	public String createEmployee(@RequestBody @Validated Employee employee) {
		return service.saveEmployee(employee);
	}

	@PutMapping("/update")
	public String updateEmployee(@RequestBody Employee employee) {
		return service.updateEmployee(employee);
	}

	@DeleteMapping("/delete/{Id}")
	public String deleteEmployee(@PathVariable("Id") int empId) {
		return service.deleteEmployee(empId);
	}

	@GetMapping("/fetch/{Id}")
	public Employee fetchEmployee(@PathVariable("Id") int empId) throws EmployeeNotFound {
		return service.getEmployee(empId);
	}

	@GetMapping("/fetchAll")
	public List<Employee> getAllEmployee() {
		return service.getAllEmployees();
	}

	@GetMapping("/fetchAllByDesg/{empDesg}")
	public List<Employee> getAllEmployeesByDesg(@PathVariable("empDesg") String empDesg) {
		return service.getEmployeesByDesg(empDesg);
	}
	
	@GetMapping("/fetchAllBetween")
	public List<Employee> getEmployeeBetween(@RequestParam ("sal1") int initialSal, @RequestParam("sal2") int finalSal) {
		return service.getEmployeeBetweenSal(initialSal, finalSal);
	}

	

}
