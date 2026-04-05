package org.example.projectadv;

public class Teachers extends Person {
    private String subject;
    private double salary;

    public Teachers(int id, String name, String subject, String address, String num, double salary, String shift)
    {
        super(id, name, address, num, shift);
        this.subject = subject;
        this.salary = salary;

    }
    public Teachers(int Id) {
        super(Id);
    }


    public Teachers(String Name) {
        super(Name);
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public double getSalary() {
        return salary;
    }


    public String getSubject() {
        return subject;
    }




}
