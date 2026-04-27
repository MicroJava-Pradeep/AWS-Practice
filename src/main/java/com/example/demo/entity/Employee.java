package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Builder;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.autoconfigure.web.WebProperties;

@Entity
@Table(name="EMPLOYEE_CRUD_TEST")
@Builder
public class Employee {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Integer empID;
    private String empName;
    private Double empSalary;
    private String empDept;
    public Employee(){

    }
    public Employee(Integer empID,String empName,Double empSalary,String empDept){
        this.empID=empID;
        this.empName=empName;
        this.empDept=empDept;
        this.empSalary=empSalary;
    }

    public void setEmpID(Integer empID){
        this.empID=empID;
    }
    public Integer getEmpID(){
        return empID;
    }
    public void setEmpName(String empName){
        this.empName=empName;
    }
    public String getEmpName(){
        return empName;
    }
    public void setEmpSalary(Double empSalary){
        this.empSalary=empSalary;
    }
    public Double getEmpSalary(){
        return empSalary;
    }
    public void setEmpDept(String empDept){

        this.empDept=empDept;
    }
    public String getEmpDept() {
        return empDept;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empID=" + empID +
                ", empName='" + empName + '\'' +
                ", empSalary=" + empSalary +
                ", empDept='" + empDept + '\'' +
                '}';
    }
}
