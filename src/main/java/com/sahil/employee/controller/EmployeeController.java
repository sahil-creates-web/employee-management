package com.sahil.employee.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sahil.employee.dto.EmployeeDto;
import com.sahil.employee.exception.handler.GlobalExceptionHandler;
import com.sahil.employee.model.Employee;
import com.sahil.employee.service.EmployeeService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@Slf4j
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final GlobalExceptionHandler globalExceptionHandler;

    private final EmployeeService service;

    public EmployeeController(EmployeeService service, GlobalExceptionHandler globalExceptionHandler) {
        this.service = service;
        this.globalExceptionHandler = globalExceptionHandler;
    }

    @PostMapping
    public ResponseEntity<EmployeeDto> create(@Valid @RequestBody EmployeeDto employeeDto) {
        EmployeeDto created = service.createEmployee(employeeDto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getEmployeeById(id));
    }

    @GetMapping
    public ResponseEntity<Page<EmployeeDto>> getAll(@PageableDefault(page = 0, size = 3) Pageable pageable) {
    	   System.out.println("Page Number: " + pageable.getPageNumber());
    	    System.out.println("Page Size: " + pageable.getPageSize());
    	    System.out.println("Sort: " + pageable.getSort());
        return ResponseEntity.ok(service.getAllEmployees(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDto> update(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeDto employeeDto) {
        return ResponseEntity.ok(service.updateEmployee(id, employeeDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteEmployee(id);
        return ResponseEntity.ok("Deleted employee with id: " + id);
    }

//	@PostMapping
//	public Employee create(@RequestBody Employee employee) {
//		return service.createEmployee(employee);
//	}
//	
//	@GetMapping("/{id}")
//	public Employee getById(@PathVariable Long id) {
//		return service.getEmployeeById(id);
//	}
//	
//	@GetMapping	
//	public List<Employee> getAll() {
//		return service.getAllEmployees();
//	}
//	
//	@PutMapping("/{id}")
//	public Employee update(@PathVariable Long id, @RequestBody Employee employee) {
//		return service.updateEmployee(id, employee);
//	}
//	
//	@DeleteMapping("/{id}")
//	public String delete(@PathVariable Long id) {
//		service.deleteEmployee(id);
//		return "Deleted Employee with id : " + id;
//	}
}
