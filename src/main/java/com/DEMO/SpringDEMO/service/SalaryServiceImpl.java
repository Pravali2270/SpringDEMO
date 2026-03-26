package com.DEMO.SpringDEMO.service;

import com.DEMO.SpringDEMO.Employee;
import com.DEMO.SpringDEMO.repo.SalaryInterface;


public class SalaryServiceImpl implements SalaryInterface {
    private Employee employee;
    private double baseSalary;

    public SalaryServiceImpl() {
        System.out.println("Salary interface bean created");
    }

    public void setEmployee(Employee employee) {
        System.out.println("Setter DI → Injecting Employee into SalaryService");
        this.employee = employee;
    }

    public void setBaseSalary(double baseSalary) {
        System.out.println("Setter DI → Setting Base Salary: " + baseSalary);
        this.baseSalary = baseSalary;
    }


    public void init(){
        System.out.println("SalaryService INIT method called, Bean initialization");
    }


    public void cleanUp(){
        System.out.println("SalaryService cleanUp method called, Bean clean up before shutdown");
    }
    @Override
    public void calculateSalary() {
        System.out.println("============Salary calculation===============");
        System.out.println("Employee info "+employee);
        System.out.println("Final salary "+(baseSalary+5000));

    }
}
