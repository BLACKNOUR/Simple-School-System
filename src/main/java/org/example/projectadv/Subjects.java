package org.example.projectadv;

public class Subjects {
    private int code;
    private String name;
    private Teachers teacher;

    public Subjects(int code) {
        this.code = code;

    }
    public Subjects(int code, String name, Teachers teacher) {
        this.code = code;
        this.name = name;
        this.teacher = teacher;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTeacher(Teachers teacher) {
        this.teacher = teacher;
    }

    public int getCode() {
        return code;
    }

    public String getName() {
        return name;
    }
    public String getTeacherName() {
        return teacher.getName();
    }
}
