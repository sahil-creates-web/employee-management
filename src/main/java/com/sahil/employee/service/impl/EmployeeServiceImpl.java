package com.sahil.employee.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import com.sahil.employee.dto.EmployeeDto;
import com.sahil.employee.exception.DuplicateEmailException;
import com.sahil.employee.exception.EmployeeNotFoundException;
import com.sahil.employee.mapper.EmployeeMapper;
import com.sahil.employee.model.Employee;
import com.sahil.employee.repository.EmployeeRepository;
import com.sahil.employee.service.EmployeeService;

import lombok.extern.slf4j.Slf4j;


@Slf4j
@Service
public class EmployeeServiceImpl implements EmployeeService{

	
	private final EmployeeRepository repository;

	
	// Constructor Injection 
	public EmployeeServiceImpl(EmployeeRepository repository) {
		this.repository = repository;
	}

	@Override
	@Transactional
	public EmployeeDto createEmployee(EmployeeDto employeeDto) {
		employeeDto.setId(null); // ensure id is null for create
		
		//validate uniqueness (simple check)
		//if this fails DataIntegrityViolationException from Global Exception is called
		repository.findByEmail(employeeDto.getEmail()).ifPresent(e -> {
			throw new DuplicateEmailException(employeeDto.getEmail());
		});
		
		// map to entity, save, map back to dto and return dto
		Employee model = EmployeeMapper.toModel(employeeDto);
		Employee saved = repository.save(model);
		
		log.info("Creating employee with email={}", employeeDto.getEmail());
		return EmployeeMapper.toDto(saved);
	}

	@Override
	@Transactional(readOnly = true)
	public EmployeeDto getEmployeeById(Long id) {
		Employee model = repository.findById(id)
				.orElseThrow( () -> new EmployeeNotFoundException(id));
		log.info("Fetching employee with id={}", id);
		return EmployeeMapper.toDto(model);
	}

	@Override
	@Transactional(readOnly = true)
	public Page<EmployeeDto> getAllEmployees(Pageable pageable) {

	    Page<Employee> page = repository.findAll(pageable);

	    return page.map(EmployeeMapper::toDto);
	}

	
	@Override
	@Transactional
	public EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto) {
		Employee existing = repository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException(id));
		
		String newEmail = employeeDto.getEmail();
		
		if(newEmail != null && !newEmail.equalsIgnoreCase(existing.getEmail())) {
			repository.findByEmail(newEmail).filter(e -> !e.getId().equals(id))
			.ifPresent(e -> {
				throw new DuplicateEmailException(newEmail);
			});
			existing.setEmail(newEmail);
		}
		
		if(employeeDto.getName() != null) existing.setName(employeeDto.getName());
		if(employeeDto.getDepartment() != null) existing.setDepartment(employeeDto.getDepartment());
		
		Employee saved = repository.save(existing);
		log.info("PUT /api/employees/{} :: payload={}", id, employeeDto);
		return EmployeeMapper.toDto(saved);
	}
	
	@Override
	@Transactional
	public void deleteEmployee(Long id) {
		if(!repository.existsById(id)) {
			throw new EmployeeNotFoundException(id);
		}
		repository.deleteById(id);
		log.warn("DELETE /api/employees/{}", id);
	}

//	@Override
//	public Employee createEmployee(Employee employee) {
//		return repository.save(employee);
//	}
//
//	@Override
//	public Employee getEmployeeById(Long id) {
//		return repository.findById(id)
//				.orElseThrow(() -> new RuntimeException("Employee with id : " + id + " not found"));
//	}
//	
//	@Override
//	public List<Employee> getAllEmployees() {
//		return repository.findAll();
//	}
//
//	@Override
//	public Employee updateEmployee(Long id, Employee employee) {
//		Employee existing = getEmployeeById(id);
//		existing.setName(employee.getName());
//		existing.setEmail(employee.getEmail());
//		existing.setDepartment(employee.getDepartment());
//		return repository.save(existing);
//	}
//
//	@Override
//	public void deleteEmployee(Long id) {
//		repository.deleteById(id);
//	}

}
