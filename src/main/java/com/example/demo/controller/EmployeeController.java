package com.example.demo.controller;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
//@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;
    public EmployeeController(EmployeeService employeeService){
        this.employeeService=employeeService;
    }

   /* @PostMapping("/save")
    public ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee){

        return new ResponseEntity<>(employeeService.createEmployee(employee), HttpStatus.CREATED);
    }*/
   /* @PostMapping("/save")
    public ResponseEntity<Employee> createEmployee(@Validated @RequestBody() Employee employee){
        return employeeService.createEmployee(employee)
                .map(emp->ResponseEntity.status(HttpStatus.CREATED).body(emp))
                .orElseThrow(()-> new RuntimeException("Employee object failed to create in DB"));*/
       /* Optional<Employee> saveEmp= Optional.ofNullable(employeeService.createEmployee(employee));
        return saveEmp
                .map(emp->ResponseEntity.status(HttpStatus.CREATED).body(emp))
                .orElseThrow(()-> new RuntimeException("Employee object failed to create"));*/
   /*@PostMapping("/save")
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee){
        Employee saveEmployee=employeeService.createEmployee(employee);
        //return //ResponseEntity.status(HttpStatus.CREATED).body(saveEmployee);
          return new ResponseEntity<>(saveEmployee,HttpStatus.CREATED);
    }*/
    @PostMapping("/save")
    public ResponseEntity<Employee> createEmployee(@Validated @RequestBody Employee employee){
        Employee saveEmp=employeeService.createEmployee(employee);
        //return new ResponseEntity<>(saveEmp, HttpStatus.CREATED);
        return ResponseEntity.status(HttpStatus.CREATED).body(saveEmp);
    }
    @GetMapping("/getAllEmployees")
    public Optional<ResponseEntity<List<Employee>>> getAllEmployees(){
            List<Employee> empGetAll = employeeService.getAllEmployees();
       return Optional.of(ResponseEntity.ok(empGetAll));

    }
    @GetMapping("/{empId}")
    public ResponseEntity<Optional<Employee>> getEmployeeById(@PathVariable Integer empId){
       Optional<Employee> empById= employeeService.getEmployeeByID(empId);
       return ResponseEntity.ok(empById);
    }
    @PutMapping("/{empID}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Integer empID, @RequestBody Employee employee) {
        Employee updateEmp = employeeService.updateEmployee(empID, employee);
        return ResponseEntity.ok(updateEmp);
    }
    @GetMapping("/department/{empDept}")
       public ResponseEntity<List<Employee>> getITEmployees(@PathVariable String empDept){
        List<Employee> employees=employeeService.findByEmpDept(empDept);
        return ResponseEntity.ok(employees);
    }
}
