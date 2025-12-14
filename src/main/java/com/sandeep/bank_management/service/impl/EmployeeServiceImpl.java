package com.sandeep.bank_management.service.impl;

import com.sandeep.bank_management.dto.Employeedto;

import com.sandeep.bank_management.entity.Employee;
import com.sandeep.bank_management.exception.EmployeeNotFoundException;
import com.sandeep.bank_management.mapper.EmployeeMapper;
import com.sandeep.bank_management.repository.EmployeeRepository;
import com.sandeep.bank_management.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService
{

    private EmployeeRepository employeeRepository;
    //private EmployeeMapper employeeMapper;


    @Override
    public Employeedto createEmployee(Employeedto employeedto) {
        Employee employee = EmployeeMapper.mapToEmployee(employeedto);
        Employee savedEmployee = employeeRepository.save(employee);
        return EmployeeMapper.mapToEmployeedto(savedEmployee);
    }

    @Override
    public Employeedto getEmployeeById(Long employeeid) {

      Employee employee =  employeeRepository.findById(employeeid).orElseThrow(()-> new EmployeeNotFoundException("Employee is not exist with given id "+employeeid));
    return EmployeeMapper.mapToEmployeedto(employee);
    }

    public void deleteEmployee(Long id) {
        // Optional: check if employee exists before deleting
        if (!employeeRepository.existsById(id)) {

            throw new RuntimeException(" Employee not found with id: " + id);
        }
        employeeRepository.deleteById(id);


    }

    @Override
    public List<Employeedto> getAllEmployee() {
       List<Employee> employees = employeeRepository.findAll();
        List<Employeedto>  employeedtos =   employees.stream().map((employee)->EmployeeMapper.mapToEmployeedto(employee)).collect(Collectors.toList());
        return employeedtos;
    }
}
