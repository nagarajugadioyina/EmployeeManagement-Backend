package com.example.service;
import org.springframework.stereotype.Service;
import com.example.repository.EmployeeRepo;
import com.example.entity.Employee;
import java.util.List;

@Service
public class EmployeeService {
	
	private final EmployeeRepo repo;
	
	public EmployeeService(EmployeeRepo repo) {
		this.repo=repo;
	}
	
	public List<Employee> getAll(){
		return repo.findAll();
	    }
	
	public Employee getEmpById(Long id) {
		return repo.findById(id).orElse(null);
	}
	public Employee addEmp(Employee emp) {
		return repo.save(emp);
	}
	public void deleteById(Long id) {
		repo.deleteById(id);
	}
	
	public Employee updateEmp(Long id,Employee emp) {
		
		Employee exists=repo.findById(id).orElse(null);
		
		if(exists!=null) {
			exists.setId(emp.getId());
			exists.setName(emp.getName());
			exists.setGender(emp.getGender());
			exists.setSalary(emp.getSalary());
			
			return repo.save(exists);
		}
		
		return null;
	}
	
	public Employee patchEmp(Long id,Employee emp) {
		
		Employee exists=repo.findById(id).orElse(null);
		
		if(exists!=null) {
			if(emp.getId()!=null) {
				exists.setId(emp.getId());
			}
			if(emp.getName()!=null) {
				exists.setName(emp.getName());
			}
			if(emp.getGender()!=null) {
				exists.setGender(emp.getGender());
			}
			if(emp.getSalary()!=null) {
				exists.setSalary(emp.getSalary());
			}
			
			return repo.save(exists);
			
		}
		
		return null;
	}
	

}
