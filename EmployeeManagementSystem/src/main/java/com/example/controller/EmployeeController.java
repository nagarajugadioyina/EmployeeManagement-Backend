package com.example.controller;
import org.springframework.web.bind.annotation.RestController;

import com.example.service.EmployeeService;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.entity.Employee;

@RestController
@RequestMapping("/employees")
@CrossOrigin(origins = {
	    "http://localhost:5173",
	    "https://employeemanagement-frontend-ten.vercel.app"
	})
public class EmployeeController {
	
	private final EmployeeService service;
	
	public EmployeeController(EmployeeService service) {
		this.service=service;
	}
	
	@GetMapping
	public List<Employee> getAll(){
		return service.getAll();
	}
	
	@GetMapping("/{id}")
	public Employee getById(@PathVariable Long id) {
		return service.getEmpById(id);
	}
	
	@PostMapping
	public Employee addEmp(@RequestBody Employee emp) {
		return service.addEmp(emp);
	}
	
	@DeleteMapping("/{id}")
	public void deleteById(@PathVariable Long id) {
		service.deleteById(id);
	}
	
	@PutMapping("/{id}")
	public Employee updateEmp(@PathVariable Long id,@RequestBody Employee emp) {
		return service.updateEmp(id, emp);
	}
	
	@PatchMapping("/{id}")
	public Employee patchEmp(@PathVariable Long id,@RequestBody Employee emp) {
		return service.patchEmp(id, emp);
	}
	

}
