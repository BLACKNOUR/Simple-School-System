package org.example.projectadv;



public class Students extends Person {

    private String level;

    private String shift;

    public Students()
    {
        super();

    }
    public Students(int id) {
        super(id);

    }
    public Students(int id, String name, String level, String address, String num, String shift) {
        super(id, name, address, num, shift);

       this.level = level;

        this.shift = shift;
    }

    public String getLevel() {
        return level;
    }


}
