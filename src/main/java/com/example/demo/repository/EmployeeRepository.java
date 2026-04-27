package com.example.demo.repository;

import com.example.demo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
    List<Employee> findByEmpDept(String empDept);
  /*  Employee creatEmployee(Employee employee);

   @Query("SELECT u FROM Employee u WHERE u.id = :empId")
    Employee getEmployeeById( Integer empId);
    //List<Employee> getAllEmployees();
    List<Employee> findAll();
    void deleteEmployeeById(Integer empId);
    Employee updateEmployee(Integer empId, Employee employee);
}*/
}
