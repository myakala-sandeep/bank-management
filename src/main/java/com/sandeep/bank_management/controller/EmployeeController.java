package com.sandeep.bank_management.controller;

import com.sandeep.bank_management.dto.Employeedto;
import com.sandeep.bank_management.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@AllArgsConstructor
@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private EmployeeService employeeService;
@PostMapping
    public ResponseEntity<Employeedto> createEmployee(@RequestBody Employeedto employeedto)
    {
        Employeedto savedemployee = employeeService.createEmployee(employeedto);
        return new ResponseEntity<>(savedemployee, HttpStatus.CREATED);
    }

    // DELETE endpoint
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return new ResponseEntity<>("Employee deleted successfully", HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Employeedto> getEmployeeById(@PathVariable(name="id") Long employeeid)
    {
        Employeedto employeedto =  employeeService.getEmployeeById(employeeid);
        return ResponseEntity.ok(employeedto);
    }
    @GetMapping("/all")
    public ResponseEntity< List<Employeedto>> getAllEmployee(){
    return ResponseEntity.ok(employeeService.getAllEmployee());
    }


}
