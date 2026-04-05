package org.example.projectadv;

public abstract class Person extends School {
    private int id;
    private String name;
    private String address;
    private String num;
    public Person()
    {

    }


    public Person(int id, String name, String address, String num , String shift) {
        super(shift);
        this.id = id;
        this.name = name;
        this.address = address;
        this.num = num;

        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (num == null || num.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty.");
        }
    }
    public Person(String name, String address, String num , String shift) {
        super(shift);
        this.name = name;
        this.address = address;
        this.num = num;

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (num == null || num.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty.");
        }
    }


    public Person(int id, String name, String address, String shift) {
        super(shift);
        this.id = id;
        this.name = name;
        this.address = address;
    }
    public Person(int id) {
        super();
        this.id = id;

    }

    public Person(String name) {
        super();
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNum(String num) {
        this.num = num;
    }

    public int getId() {
        return id;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getNum() {
        return num;
    }

}
