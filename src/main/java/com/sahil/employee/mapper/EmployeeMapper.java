package com.sahil.employee.mapper;

import com.sahil.employee.dto.EmployeeDto;
import com.sahil.employee.model.Employee;

public class EmployeeMapper {
	
	public static EmployeeDto toDto(Employee employee) {
		EmployeeDto dto = new EmployeeDto();
		dto.setId(employee.getId());
		dto.setName(employee.getName());
		dto.setEmail(employee.getEmail());
		dto.setDepartment(employee.getDepartment());
		return dto;
	}
	
	public static Employee toModel(EmployeeDto dto) {
		Employee employee = new Employee();
		employee.setId(dto.getId());
		employee.setName(dto.getName());
		employee.setEmail(dto.getEmail());
		employee.setDepartment(dto.getDepartment());
		return employee;
	}
}