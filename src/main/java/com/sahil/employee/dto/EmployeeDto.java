package com.sahil.employee.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import lombok.Data;


@Data
public class EmployeeDto {
	
	private Long id;
	
	@NotBlank(message = "*Name is a required field cannot be empty")
	private String name;
	
	@Email(message = "*Email is a required field cannot be empty")
	private String email;
	
	@NotBlank(message = "*Department is a required field cannot be empty")
	private String department;
}
