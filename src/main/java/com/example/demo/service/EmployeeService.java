package com.example.demo.service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }

  /*  public Optional<Employee> createEmployee(Employee employee){
        //return employeeRepository.creatEmployee(employee);
       return Optional.ofNullable(employeeRepository.save(employee));
    }*/
  public Employee createEmployee(Employee employee){
      //return employeeRepository.creatEmployee(employee);
      return employeeRepository.save(employee);
  }
    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }
    public Optional<Employee> getEmployeeByID(Integer empId){

        return employeeRepository.findById(empId);
    }
    public Employee updateEmployee(Integer empID, Employee employee){
      Employee existing=employeeRepository.findById(empID)
              .orElseThrow(()->new RuntimeException("Id does not exists"));
        Employee updated = Employee.builder()
                .empID(existing.getEmpID())   // VERY IMPORTANT
                .empName(employee.getEmpName())
                .empSalary(employee.getEmpSalary())
                .empDept(employee.getEmpDept())
                .build();
        return employeeRepository.save(updated);
    }
    public List<Employee> findByEmpDept(String empDept){
      List<Employee> itList= employeeRepository.findByEmpDept(empDept);
      long avgSal= (long)  itList.stream()
              .filter(e->e.getEmpDept().equals("IT"))
              .mapToDouble(Employee::getEmpSalary)
              .average()
              .orElse(0.0);
        System.out.println("Average salary =====   " +avgSal);
      return itList;
    }

}
