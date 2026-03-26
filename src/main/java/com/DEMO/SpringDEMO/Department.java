package com.DEMO.SpringDEMO;

public class Department {
    private String deptName;
    private String location;

    //prototype
    public Department(String deptName, String location) {
        System.out.println("Department bean is created (prototype) "+this.hashCode());
        this.deptName = deptName;
        this.location = location;
    }

    @Override
    public String toString() {
        return "Department "+deptName +"- location "+location+" "+this.hashCode();
    }
}
