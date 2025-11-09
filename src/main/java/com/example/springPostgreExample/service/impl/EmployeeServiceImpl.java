package com.example.springPostgreExample.service.impl;

import com.example.springPostgreExample.dto.EmployeeDto;
import com.example.springPostgreExample.entity.Employee;
import com.example.springPostgreExample.mapper.EmployeeMapper;
import com.example.springPostgreExample.repository.EmployeeRepository;
import com.example.springPostgreExample.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private EmployeeRepository employeeRepository;

    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        Employee employee= EmployeeMapper.mapToEmployee(employeeDto);
        Employee savedEmployee=employeeRepository.save(employee);
        return EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }
}
