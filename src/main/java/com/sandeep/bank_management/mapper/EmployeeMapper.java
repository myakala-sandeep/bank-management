package com.sandeep.bank_management.mapper;

import com.sandeep.bank_management.dto.Employeedto;
import com.sandeep.bank_management.entity.Employee;

public class EmployeeMapper {

    public static Employeedto mapToEmployeedto(Employee employee) {
        return new Employeedto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail()
          );
    }

    public static Employee mapToEmployee(Employeedto employeedto) {
        return new Employee(
                employeedto.getId(),
                employeedto.getFirstName(),
                employeedto.getLastName(),
                employeedto.getEmail()
        );
    }
}

