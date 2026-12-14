package com.amey.java8;

public class Employee {

    int id;
    String name;
    Integer managerId;
    int deptId;
    double salary;

    public Employee(int id, String name, Integer managerId, int deptId, double salary) {
        this.id = id;
        this.name = name;
        this.managerId = managerId;
        this.deptId = deptId;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getManagerId() {
        return managerId;
    }

    public void setManagerId(Integer managerId) {
        this.managerId = managerId;
    }

    public int getDeptId() {
        return deptId;
    }

    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
