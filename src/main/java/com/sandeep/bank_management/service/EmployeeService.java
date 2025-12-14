package com.sandeep.bank_management.service;

import com.sandeep.bank_management.dto.Employeedto;

import java.util.List;


public interface EmployeeService {

    Employeedto createEmployee(Employeedto employeedto);
    Employeedto getEmployeeById(Long employeeid);
    void deleteEmployee(Long id);
    List<Employeedto> getAllEmployee();

}


