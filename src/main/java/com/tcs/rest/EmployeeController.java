package com.tcs.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private List<Employee> employeeList = new ArrayList<>();

    // Add Employee
    @PostMapping("/add")
    public ResponseEntity<String> addEmployee(@RequestBody Employee emp) {
        employeeList.add(emp);
        return ResponseEntity.ok("EmployeeAddedSuccessfully");
    }

    // Get All Employees
    @GetMapping("/all")
    public List<Employee> getAllEmployees() {
        return employeeList;
    }

    // Update Employee
    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateEmployee(@PathVariable Long id,
                                                 @RequestBody Employee emp) {

        for (Employee e : employeeList) {
            if (e.getEmployeeNumber().equals(id)) {
                e.setEmployeeName(emp.getEmployeeName());
                e.setEmployeeDesignation(emp.getEmployeeDesignation());
                e.setEmployeeLocation(emp.getEmployeeLocation());
                e.setDepartment(emp.getDepartment());
                return ResponseEntity.ok("Employee Updated Successfully");
            }
        }

        return ResponseEntity.badRequest().body("Employee Not Found");
    }
}