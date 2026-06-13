package com.example.EMS.service;

import com.example.EMS.dto.EmployeeDto;
import com.example.EMS.entity.Employee;
import com.example.EMS.exception.ResourceNotFoundException;
import com.example.EMS.mapper.EmployeeMapper;
import com.example.EMS.repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor

public class EmployeeServiceimpl implements  EmployeeService{
    private EmployeeRepository employeeRepository;

    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {

        Employee employee = EmployeeMapper .mapToEmployee(employeeDto);
        Employee createEmployee = employeeRepository.save(employee);

        return EmployeeMapper.mapToEmployeeDto(createEmployee);

    }

    @Override
    public EmployeeDto getEmployeeById(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId).orElseThrow(() -> new ResourceNotFoundException("Employee is not exist:" + employeeId));

        return EmployeeMapper.mapToEmployeeDto(employee);
    }

    @Override
    public List<EmployeeDto> getAllEmployee() {
        List<Employee> employees = employeeRepository.findAll();
        return employees.stream().map((employee ) -> EmployeeMapper.mapToEmployeeDto(employee)).collect(Collectors.toList());
    }

    @Override
    public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updateEmployee) {
        Employee employee = employeeRepository.findById(employeeId).orElseThrow( ()
        -> new ResourceNotFoundException("employess is not exist:" + employeeId));



        employee.setFirstName(updateEmployee.getFirstName());
        employee.setLastName(updateEmployee.getLastName());
        employee.setEmail(updateEmployee.getEmail());

        Employee updatedEmployee = employeeRepository.save(employee);
        return EmployeeMapper.mapToEmployeeDto(updatedEmployee);

    }

    @Override
    public void deleteEmployee(Long employeeId) { Employee employee = employeeRepository.findById(employeeId).orElseThrow( ()
            -> new ResourceNotFoundException("Employess is not exist:" + employeeId));
        employeeRepository.deleteById(employeeId);


    }
}

