package org.example.projectadv;

public class Manager extends Person {
    private double salary;

    public Manager(int id, String name, String address, String num, double salary, String shift) {

        super(id,name, address, num, shift);

        this.salary=salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
    public double getSalary() {
        return salary;
    }
}
