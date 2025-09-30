package com.interview.Test.controller;

import com.interview.Test.Entity.Employee;
import com.interview.Test.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    private static Integer ly(Employee i) {
        return i.getAge();
    }

    @GetMapping("/getEmployee/{id}")
    public Employee getEmployeeWithId(@PathVariable Long id) {
        return employeeService.getEmployeeWithId(id).orElse(null);
    }

    @GetMapping("/getEmployees")
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @PostMapping("/createEmployee")
    public String createNewEmployee(@RequestBody Employee newEmployee) {
        Employee createdEmployee = employeeService.createNewEmployee(newEmployee);
        return "Employee created in database. ";
    }

    @GetMapping("/getAgeSortedEmployees")
    public List<Employee> getAgeSortedEmployeeList() {
        List<Employee> employeeList = getAllEmployees();
        employeeList.sort(Comparator.comparing(Employee::getAge));
        return employeeList;
    }
}
