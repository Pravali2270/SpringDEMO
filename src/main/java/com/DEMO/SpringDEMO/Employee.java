package com.DEMO.SpringDEMO;

public class Employee {
    private String name;
    private int id;
    private Department department;

    public Employee() {
        System.out.println("Employee object created "+this.hashCode());
    }

    public void setName(String name) {
        System.out.println("Setting name "+name);
        this.name = name;
    }

    public void setId(int id) {
        System.out.println("Setting employee Id "+id);
        this.id = id;
    }

    public void setDepartment(Department department) {
        System.out.println("Setting Department into employee "+department);
        this.department = department;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", department=" + department +
                '}';
    }
}
