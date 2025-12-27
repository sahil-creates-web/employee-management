package com.sahil.employee.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.sahil.employee.dto.EmployeeDto;

public interface EmployeeService {
//	Employee createEmployee(EmployeeDto employeedto);
//	Employee getEmployeeById(Long id);
//	List<Employee> getAllEmployees();
//	Employee updateEmployee(Long id, Employee employee);
//	void deleteEmployee(Long id);
	
	EmployeeDto createEmployee(EmployeeDto employeeDto);
	EmployeeDto getEmployeeById(Long id);
	Page<EmployeeDto> getAllEmployees(Pageable pageable);
	EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto);
	void deleteEmployee(Long id);
}