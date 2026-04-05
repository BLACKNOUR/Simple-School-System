package org.example.projectadv;


import java.util.ArrayList;
import java.util.List;

public class Data {
    private List<Students> students = new ArrayList<>();
    private List<Teachers> teachers = new ArrayList<>();
    private List<Subjects> subjects = new ArrayList<>();


    public int binarySearchId(ArrayList<Integer> list, int l, int h, int value) {
        while (l <= h) {
            int m = l + (h - l) / 2;
            int midVal = list.get(m);

            if (midVal == value) {
                return midVal;
            } else if (midVal < value) {
                l = m + 1;
            } else {
                h = m - 1;
            }
        }

        return -1;
    }
    public String binarySearchName(ArrayList<String> list, int l, int h, String value) {
        while (l <= h) {
            int m = l + (h - l) / 2;
            String midVal = list.get(m);
            int cmp = midVal.compareTo(value);

            if (cmp == 0) {
                return midVal;
            } else if (cmp < 0) {
                l = m + 1;
            } else {
                h = m - 1;
            }
        }
        return null;
    }
    public  void insertionSortId(List<Integer> list, int n) {
        int key, j;

        for (int i = 1; i < n; i++) {

            key = list.get(i);

            j = i - 1;

            while (j >= 0 && list.get(j) > key) {

                list.set(j + 1, list.get(j));;
                j = j - 1;

            }
            list.set(j + 1, key);

        }

    }
    public static void insertionSortName(ArrayList<String> list, int n) {
        for (int i = 1; i < n; i++) {
            String key = list.get(i);
            int j = i - 1;


            while (j >= 0 && list.get(j).compareTo(key) > 0) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }



    public void showStudents() {
        if (students.isEmpty()) {
            System.out.println("No students to display.");
        } else {
            for (Students s : students) {
                System.out.println("Student ID: " + s.getId() + ", Name: " + s.getName() + ", Level: " + s.getLevel());
            }
        }
    }


    public void showTeachers() {
        if (teachers.isEmpty()) {
            System.out.println("No teachers to display.");
        } else {
            for (Teachers t : teachers) {
                System.out.println("Teacher ID: " + t.getId() + ", Name: " + t.getName() + ", Subject: " + t.getSubject() + ", Salary: " + t.getSalary());
            }
        }
    }


    public String searchStudentByName(List<Students> students,String nameTextFiled) {
        ArrayList<String> sortName = new ArrayList<>();
        int size = students.size();
        for(int i = 0; i < size; i++) {
            sortName.add(students.get(i).getName());
        }
        insertionSortName(sortName, size);
        return binarySearchName(sortName, 0, size - 1, nameTextFiled);

    }


    public int searchStudentById (List<Students>students,int dataTextFiled)  {


        ArrayList<Integer> sortId = new ArrayList<>();

            int size = students.size();
            for (int i = 0; i < size; i++) {
                sortId.add(students.get(i).getId());
            }
            insertionSortId(sortId, size);

        return binarySearchId(sortId, 0, size - 1, dataTextFiled);

    }


    public String searchTeacherByName(List<Teachers> teachers,String nameTextFiled) {
        ArrayList<String> sortName = new ArrayList<>();
        int size = teachers.size();
        for(int i = 0; i < size; i++) {
            sortName.add(teachers.get(i).getName());
        }
        insertionSortName(sortName, size);
        return binarySearchName(sortName, 0, size - 1, nameTextFiled);



    }


    public int searchTeacherById(List<Teachers> teachers,int idTextFiled) {
        ArrayList<Integer> sortId = new ArrayList<>();
        int size = teachers.size();
        for(int i = 0; i < size; i++) {
            sortId.add(teachers.get(i).getId());
        }
        insertionSortId(sortId, size);
        return binarySearchId(sortId, 0, size - 1, idTextFiled);
    }


    public List<Students> sortStudentsByName(List<Students> students)
    {
        ArrayList<String> sortName = new ArrayList<>();
        for (int i = 0; i < students.size(); i++) {
            sortName.add(students.get(i).getName());
        }
        insertionSortName(sortName, sortName.size());
        ArrayList<Students> tableStudent = new ArrayList<>(students);


        for (int i = 0; i < students.size(); i++) {

            tableStudent.get(i).setName(sortName.get(i)); ;
        }

        return tableStudent;
    }


    public List<Students> sortStudentsById(List <Students> students) {
        ArrayList<Integer> sortId = new ArrayList<>();
        for (int i = 0; i < students.size(); i++) {
            sortId.add(students.get(i).getId());
        }
        insertionSortId(sortId,sortId.size());
        ArrayList<Students> tableStudent = new ArrayList<>(students);


        for (int i = 0; i < students.size(); i++) {

            tableStudent.get(i).setId(sortId.get(i)); ;
        }

        return tableStudent;


    }

    public List<Teachers> sortTeachersByName(List<Teachers> teachers) {
        ArrayList<String> sortName = new ArrayList<>();
        for (int i = 0; i < teachers.size(); i++) {
            sortName.add(teachers.get(i).getName());
        }
        insertionSortName(sortName,sortName.size());
        ArrayList<Teachers> tableTeachers = new ArrayList<>(teachers);


        for (int i = 0; i < teachers.size(); i++) {

            tableTeachers.get(i).setName(sortName.get(i)); ;
        }

        return tableTeachers;

    }

    public List<Teachers> sortTeachersById(List<Teachers> teachers) {
        ArrayList<Integer> sortId = new ArrayList<>();
        for (int i = 0; i < teachers.size(); i++) {
            sortId.add(teachers.get(i).getId());
        }
        insertionSortId(sortId,sortId.size());
        ArrayList<Teachers> tableTeachers = new ArrayList<>(teachers);


        for (int i = 0; i < teachers.size(); i++) {

            tableTeachers.get(i).setId(sortId.get(i)); ;
        }

        return tableTeachers;

    }

    public int searchSubjectByCode (List<Subjects>subjects,int dataTextFiled)  {


        ArrayList<Integer> sortCode = new ArrayList<>();

        int size = subjects.size();
        for (int i = 0; i < size; i++) {
            sortCode.add(subjects.get(i).getCode());
        }
        insertionSortId(sortCode, size);

        return binarySearchId(sortCode, 0, size - 1, dataTextFiled);

    }
    public String searchSubjectByName(List<Subjects> subjects,String nameTextFiled) {
        ArrayList<String> sortName = new ArrayList<>();
        int size = subjects.size();
        for(int i = 0; i < size; i++) {
            sortName.add(subjects.get(i).getName());
        }
        insertionSortName(sortName, size);
        return binarySearchName(sortName, 0, size - 1, nameTextFiled);

    }
    public List<Subjects> sortSubjectsByCode(List <Subjects> subjects) {
        ArrayList<Integer> sortId = new ArrayList<>();
        for (int i = 0; i < subjects.size(); i++) {
            sortId.add(subjects.get(i).getCode());
        }
        insertionSortId(sortId,sortId.size());
        ArrayList<Subjects> tableSubject = new ArrayList<>(subjects);


        for (int i = 0; i < subjects.size(); i++) {

            tableSubject.get(i).setCode(sortId.get(i)); ;
        }

        return tableSubject;


    }
    public List<Subjects> sortSubjectsByName(List<Subjects> subjects) {
        ArrayList<String> sortName = new ArrayList<>();
        for (int i = 0; i < subjects.size(); i++) {
            sortName.add(subjects.get(i).getName());
        }
        insertionSortName(sortName,sortName.size());
        ArrayList<Subjects> tableSubject = new ArrayList<>(subjects);


        for (int i = 0; i < subjects.size(); i++) {

            tableSubject.get(i).setName(sortName.get(i)); ;
        }

        return tableSubject;

    }
}
