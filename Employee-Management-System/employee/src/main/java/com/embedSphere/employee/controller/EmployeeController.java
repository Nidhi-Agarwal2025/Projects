package com.embedSphere.employee.controller;


import com.embedSphere.employee.entity.Employee;
import com.embedSphere.employee.repository.EmployeeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.embedSphere.employee.service.EmployeeService;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;
    private final EmployeeService employeeService;

    @PostMapping("/employee")
    public Employee postEmployee(@RequestBody Employee employee){
        return employeeRepository.save(employee);
    }

    @GetMapping("/employees")
    public List<Employee> getEmployees(){
        return employeeRepository.findAll();
    }

    @DeleteMapping("/employee/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id){
        try{
//            employeeRepository.deleteById(id);
            employeeService.deleteEmployee(id);
            return new ResponseEntity<>("Employee with id " + id + " deleted", HttpStatus.OK);
        }catch(EntityNotFoundException e){
            return new ResponseEntity<>("Employee with id " + id + " not found", HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/employee/{id}")
    public ResponseEntity<?> getEmployeeById(@PathVariable Long id){
        Employee employee = employeeService.getEmployeeById(id);
        if(employee == null){
            return new ResponseEntity<>("Employee with id " + id + " not found", HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(employee, HttpStatus.OK);
        }
    }

    @PatchMapping("/employee/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Long id, @RequestBody Employee employee){
        System.out.println("Employee with id " + id + " updated" +  employee.getEmail());
        Employee updatedEmployee = employeeService.updateEmployee(id, employee);
        if(updatedEmployee == null){
            return new ResponseEntity<>("Employee with id " + id + " not found", HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(updatedEmployee, HttpStatus.OK);
        }
    }
}
