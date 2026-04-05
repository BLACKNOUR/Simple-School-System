package org.example.projectadv;

import javafx.application.Application;
import javafx.beans.value.ObservableValue;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.GridPane;
import javafx.util.Callback;

/// /////////////////////////////////////////////////////////////////////////////////

public class HelloApplication extends Application {

    private Connection conn;
    private ResultSet res1;
    private ResultSet res2;
    private ResultSet res3;

    private PreparedStatement pst1;
    private PreparedStatement pst2;
    private PreparedStatement pst3;

    private ObservableList<Students> datast;
    private ObservableList<Teachers> datatu;
    private ObservableList<Subjects> datasu;

    TableView<Students> st;
    TableView<Teachers> tu;
    TableView<Subjects> su;

    @Override
    public void start(Stage primaryStage) throws SQLException, Exception {
//////////////// ///////////////////////////////    LABELS
        Label ls1 = new Label("ID");
        Label lt1 = new Label("ID");
        Label lj1 = new Label("CODE");
        Label ls2 = new Label("NAME");
        Label lt2 = new Label("NAME");
        Label lj2 = new Label("NAME");
        Label ls3 = new Label("LV");
        Label ls4 = new Label("PHONE NUMBER");
        Label lt3 = new Label("PHONE NUMBER");
        Label lt4 = new Label("Subject");
        Label lj3 = new Label("Teacher");
        Label ls5 = new Label("Address");
        Label ls6 = new Label("SHIFT");
        Label lt5 = new Label("SHIFT");
        Label lt6 = new Label("Address");
        Label lt7 = new Label("Salary");
        Label se = new Label("Search");
        Label ST = new Label("(STUDENT)    ");
        Label TU = new Label("(TEACHER)    ");
        Label SU = new Label("(SUBJECT)    ");
        Label userLabel = new Label("Manager:");
        Label passLabel = new Label("Password:");
//////////////////////////////////////////// TEXT FEILDS
        TextField t1 = new TextField();
        TextField tt1 = new TextField();
        TextField tj1 = new TextField();
        TextField t2 = new TextField();
        TextField tt2 = new TextField();
        TextField tj2 = new TextField();
        TextField t3 = new TextField();
        TextField tj3 = new TextField();
        TextField t4 = new TextField();
        TextField tt3 = new TextField();
        TextField tt4 = new TextField();
        TextField t5 = new TextField();
        TextField t6 = new TextField();
        TextField tt5 = new TextField();
        TextField tt6 = new TextField();
        TextField tt7 = new TextField();
        PasswordField passField = new PasswordField();
        TextField userField = new TextField();
/////////////////////////////////////////////////////////// Buttons
        Button astB = new Button("Add Student");
        Button dstB = new Button("Delete by Id");
        Button atB = new Button("Add Teacher");
        Button dtB = new Button("Delete by Id");

        Button asuB = new Button("Add Subject");
        Button dsuB = new Button("Delete by Code");
        Button sorB = new Button("Sort by Id");
        Button sorB2 = new Button("Sort by name");
        Button loginButton = new Button("Login");
        Button searchButtonById = new Button("Search by Id Or Code");
        Button searchButtonByName = new Button("Search by Name");
        TextField searchField = new TextField();
        searchField.setPromptText("Search...");
///// ///////////////////////////////////////////////////////////////////GRID
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setVgap(10);
        grid.setHgap(10);
        grid.add(userLabel, 0, 0);
        grid.add(userField, 1, 0);
        grid.add(passLabel, 0, 1);
        grid.add(passField, 1, 1);
        grid.add(loginButton, 1, 2);

///////////////////////////////////////////////////////////////////////// TABELS

        st = new TableView<>();
        tu = new TableView<>();
        su = new TableView<>();

        st.setPrefSize(1100, 150);
        tu.setPrefSize(1100, 150);
        su.setPrefSize(1100, 150);

        TableColumn<Students, Integer> st1 = new TableColumn<>("ID");
        st1.setMinWidth(200);
        st1.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Students, String> st2 = new TableColumn<>("NAME");
        st2.setMinWidth(300);
        st2.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Students, String> st3 = new TableColumn<>("LV");
        st3.setMinWidth(200);
        st3.setCellValueFactory(new PropertyValueFactory<>("level"));

        TableColumn<Students, String> st4 = new TableColumn<>("ADDRESS");
        st4.setMinWidth(300);
        st4.setCellValueFactory(new PropertyValueFactory<>("address"));

        TableColumn<Students, String> st5 = new TableColumn<>("PHONE NUMBER");
        st5.setMinWidth(300);
        st5.setCellValueFactory(new PropertyValueFactory<>("num"));

        TableColumn<Students, String> st6 = new TableColumn<>("SHIFT");
        st6.setMinWidth(200);
        st6.setCellValueFactory(new PropertyValueFactory<>("shift"));

        st.getColumns().add(st1);
        st.getColumns().add(st2);
        st.getColumns().add(st3);
        st.getColumns().add(st4);
        st.getColumns().add(st5);
        st.getColumns().add(st6);
/////////////////////////////////////
        TableColumn<Teachers, Integer> tu1 = new TableColumn<>("ID");
        tu1.setMinWidth(100);
        tu1.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Teachers, String> tu2 = new TableColumn<>("NAME");
        tu2.setMinWidth(300);
        tu2.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Teachers, String> tu3 = new TableColumn<>("SUBJECT");
        tu3.setMinWidth(200);
        tu3.setCellValueFactory(new PropertyValueFactory<>("subject"));

        TableColumn<Teachers, String> tu4 = new TableColumn<>("ADDRESS");
        tu4.setMinWidth(300);
        tu4.setCellValueFactory(new PropertyValueFactory<>("address"));

        TableColumn<Teachers, String> tu5 = new TableColumn<>("PHONE NUMBER");
        tu5.setMinWidth(200);
        tu5.setCellValueFactory(new PropertyValueFactory<>("num"));

        TableColumn<Teachers, Double> tu6 = new TableColumn<>("SALARY");
        tu6.setMinWidth(200);
        tu6.setCellValueFactory(new PropertyValueFactory<>("salary"));

        TableColumn<Teachers, String> tu7 = new TableColumn<>("SHIFT");
        tu7.setMinWidth(200);
        tu7.setCellValueFactory(new PropertyValueFactory<>("shift"));


        tu.getColumns().add(tu1);
        tu.getColumns().add(tu2);
        tu.getColumns().add(tu3);
        tu.getColumns().add(tu4);
        tu.getColumns().add(tu5);
        tu.getColumns().add(tu6);
        tu.getColumns().add(tu7);
        //////////////////////////////////
        TableColumn<Subjects, Integer> su1 = new TableColumn<>("CODE");
        su1.setMinWidth(500);
        su1.setCellValueFactory(new PropertyValueFactory<>("code"));

        TableColumn<Subjects, String> su2 = new TableColumn<>("NAME");
        su2.setMinWidth(500);
        su2.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Subjects, String> su3 = new TableColumn<>("TEACHER");
        su3.setMinWidth(500);
        su3.setCellValueFactory(new PropertyValueFactory<>("teacherName"));

        su.getColumns().add(su1);
        su.getColumns().add(su2);
        su.getColumns().add(su3);
        show();
//////////////////////////////////////////////////////////// /////////// H-BOXS
        HBox topMenu = new HBox(10, searchButtonById, searchButtonByName, searchField, sorB, sorB2);
        topMenu.setPadding(new Insets(10));
        HBox MenuST = new HBox(10, ST, ls1, t1, ls2, t2, ls3, t3, ls4, t4, ls5, t5, ls6, t6, astB, dstB);
        MenuST.setPadding(new Insets(10));
        HBox MenuTH = new HBox(10, TU, lt1, tt1, lt2, tt2, lt3, tt3, lt4, tt4, lt5, tt5, lt6, tt6, lt7, tt7);
        MenuTH.setPadding(new Insets(10));
        HBox MenuTH2 = new HBox(10, atB, dtB);
        MenuTH.setPadding(new Insets(10));
        HBox MenuSJ = new HBox(10, SU, lj1, tj1, lj2, tj2, lj3, tj3, asuB, dsuB);
        MenuSJ.setPadding(new Insets(10));
/////////////////////////////////////////////////////////////////////////// V-BOX
        VBox layout = new VBox(10, topMenu, MenuST, st, MenuTH, MenuTH2, tu, MenuSJ, su);
        layout.setPadding(new Insets(10));
/////////////////////////////////////////////////////////////////////////// SHOW
        Scene scene2 = new Scene(layout, 1500, 800);
        Scene scene = new Scene(grid, 400, 200);
        scene.getStylesheets().add("style.css");
        scene2.getStylesheets().add("style.css");
        primaryStage.setScene(scene);
        primaryStage.setTitle("School Management System");
        primaryStage.show();
        ///////////////////////////////////////////////////////////////////////////////// BUTTON FUN
        loginButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                // Simple authentication check
                if (userField.getText().equals("admin") && passField.getText().equals("1234")) {
                    primaryStage.setScene(scene2);
                } else {
                    Alert alert = new Alert(Alert.AlertType.ERROR, "Incorrect username or password.");
                    alert.showAndWait();
                }
            }
        });

        /// //////////////////////////////


        astB.setOnAction(ActionEvent -> {

            if (t1.getText().isEmpty() || t2.getText().isEmpty() || t3.getText().isEmpty() || t5.getText().isEmpty() || t4.getText().isEmpty() || t6.getText().isEmpty()) {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Input Error");
                alert.setHeaderText("Missing Required Fields");
                alert.setContentText("Please make sure any fields are not empty.");
                alert.showAndWait();

            } else {

                int id = Integer.parseInt(t1.getText());
                String name = String.valueOf(t2.getText());
                String level = t3.getText();
                String address = t5.getText();
                String phoneNumber = t4.getText();
                String shift = t6.getText();

                Students student = new Students(id, name, level, address, phoneNumber, shift);
                try {
                    addStudents(student);
                } catch (NumberFormatException e) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Format Error");
                    alert.setHeaderText("Invalid Number Format");
                    alert.setContentText("ID must be an integer .");
                    alert.showAndWait();
                } catch (SQLException | ClassNotFoundException e) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Database Error");
                    alert.setHeaderText("Failed to Add Students");
                    alert.setContentText(e.getMessage());
                    alert.showAndWait();
                }
            }

        });
        /// ///////////////////////////
        atB.setOnAction(ActionEvent -> {
            if (tt1.getText().isEmpty() || tt7.getText().isEmpty() || tt2.getText().isEmpty() || tt4.getText().isEmpty() || tt6.getText().isEmpty() || tt3.getText().isEmpty() || tt5.getText().isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Input Error");
                alert.setHeaderText("Missing Required Fields");
                alert.setContentText("Please make sure any fields are not empty.");
                alert.showAndWait();
            } else {
                try {
                    int id = Integer.parseInt(tt1.getText());
                    String name = tt2.getText();
                    String subject = tt4.getText();
                    String address = tt6.getText();
                    String phoneNumber = tt3.getText();
                    double salary = Double.parseDouble(tt7.getText());
                    String shift = tt5.getText();

                    Teachers teachers = new Teachers(id, name, subject, address, phoneNumber, salary, shift);

                    addTeacher(teachers);

                } catch (NumberFormatException e) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Format Error");
                    alert.setHeaderText("Invalid Number Format");
                    alert.setContentText("ID must be an integer and salary must be a number.");
                    alert.showAndWait();
                } catch (SQLException | ClassNotFoundException e) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Database Error");
                    alert.setHeaderText("Failed to Add Teacher");
                    alert.setContentText(e.getMessage());
                    alert.showAndWait();
                }
            }
        });


        asuB.setOnAction(ActionEvent -> {
            if (tj1.getText().isEmpty() || tj2.getText().isEmpty() || tj3.getText().isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Input Error");
                alert.setHeaderText("Missing Required Fields");
                alert.setContentText("Please make sure any fields are not empty.");
                alert.showAndWait();
            } else {
                int code = Integer.parseInt(tj1.getText());
                String name = tj2.getText();
                String teacher_Name = tj3.getText();
                Teachers teacher = new Teachers(teacher_Name);

                Subjects subjects = new Subjects(code, name, teacher);

                try {
                    addSubjects(subjects);
                } catch (NumberFormatException e) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Format Error");
                    alert.setHeaderText("Invalid Number Format");
                    alert.setContentText("Code must be an integer.");
                    alert.showAndWait();
                } catch (ClassNotFoundException | SQLException e) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Database Error");
                    alert.setHeaderText("Failed to Add Subject");
                    alert.setContentText(e.getMessage());
                    alert.showAndWait();
                }

            }
        });

        Data sortStudents = new Data();
        Data sortTeachers = new Data();
        sorB.setOnAction(ActionEvent -> {
            List<Students> studentsSortId = sortStudents.sortStudentsById(datast);
            List<Teachers> teachersSortId = sortTeachers.sortTeachersById(datatu);

            datast.setAll(studentsSortId);
            datatu.setAll(teachersSortId);


        });
        sorB2.setOnAction(ActionEvent -> {
            List<Students> studentsSortName = sortStudents.sortStudentsByName(datast);
            List<Teachers> teachersSortName = sortTeachers.sortTeachersByName(datatu);
            datast.setAll(studentsSortName);
            datatu.setAll(teachersSortName);


        });
        dstB.setOnAction(ActionEvent -> {
            if (t1.getText() != null && !t1.getText().isEmpty()) {
                int id = Integer.parseInt(t1.getText());
                Students deleteStudents = new Students(id);

                try {
                    deleteStudents(deleteStudents);
                } catch (ClassNotFoundException | SQLException e) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Exception Error");
                    alert.setHeaderText("An error occurred while deleting the student.");
                    alert.setContentText(e.getMessage());
                    alert.showAndWait();
                }
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Empty Field");
                alert.setHeaderText("Id is Empty");
                alert.setContentText("Please enter a valid student ID.");
                alert.showAndWait();
            }
        });
        dtB.setOnAction(A -> {

            if (tt1.getText().isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Input Error");
                alert.setHeaderText("ID is Required");
                alert.setContentText("Please enter the teacher's ID.");
                alert.showAndWait();
            } else {
                try {
                    int id = Integer.parseInt(tt1.getText());
                    Teachers deleteTeacher = new Teachers(id);

                    deleteTeachers(deleteTeacher);

                } catch (NumberFormatException e) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Format Error");
                    alert.setHeaderText("Invalid ID Format");
                    alert.setContentText("ID must be a valid number.");
                    alert.showAndWait();

                } catch (ClassNotFoundException | SQLException e) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Database Error");
                    alert.setHeaderText("Failed to Delete Teacher");
                    alert.setContentText(e.getMessage());
                    alert.showAndWait();
                }
            }


        });
        dsuB.setOnAction(ActionEvent -> {

            if (tj1.getText().isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Input Error");
                alert.setHeaderText("Subject Code is Required");
                alert.setContentText("Please enter the subject code.");
                alert.showAndWait();
            } else {
                try {
                    int code = Integer.parseInt(tj1.getText());
                    Subjects deleteSubject = new Subjects(code);

                    deleteSubject(deleteSubject);

                } catch (NumberFormatException e) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Format Error");
                    alert.setHeaderText("Invalid Code Format");
                    alert.setContentText("Subject code must be a valid number.");
                    alert.showAndWait();

                } catch (ClassNotFoundException | SQLException e) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Database Error");
                    alert.setHeaderText("Failed to Delete Subject");
                    alert.setContentText(e.getMessage());
                    alert.showAndWait();
                }
            }


        });


        Data searchStudents = new Data();
        Data searchTeachers = new Data();
        Data searchSubject = new Data();

        searchButtonById.setOnAction(ActionEvent -> {
            try {
                int id = Integer.parseInt(searchField.getText());

                int resultSt = searchStudents.searchStudentById(datast, id);
                int resultTe = searchTeachers.searchTeacherById(datatu, id);
                int resultSj = searchSubject.searchSubjectByCode(datasu, id);

                if (resultSt != -1) {
                    for (Students s : datast) {
                        if (s.getId() == id) {
                            Alert foundAlert = new Alert(Alert.AlertType.INFORMATION);
                            foundAlert.setTitle("Search Result");
                            foundAlert.setHeaderText("Student Found");
                            foundAlert.setContentText("ID: " + s.getId() + "\nName: " + s.getName() + "\nLevel: " + s.getLevel());
                            foundAlert.showAndWait();
                            break;
                        }
                    }
                } else if (resultTe != -1) {
                    for (Teachers t : datatu) {
                        if (t.getId() == id) {
                            Alert foundAlert = new Alert(Alert.AlertType.INFORMATION);
                            foundAlert.setTitle("Search Result");
                            foundAlert.setHeaderText("Teacher Found");
                            foundAlert.setContentText("ID: " + t.getId() + "\nName: " + t.getName() + "\nSubject: " + t.getSubject() + "\nSalary: " + t.getSalary());
                            foundAlert.showAndWait();
                            break;
                        }
                    }

                } else if (resultSj != -1) {
                    for (Subjects s : datasu) {
                        if (s.getCode() == id) {
                            Alert foundAlert = new Alert(Alert.AlertType.INFORMATION);
                            foundAlert.setTitle("Search Result");
                            foundAlert.setHeaderText("Subject Found");
                            foundAlert.setContentText("Code: " + s.getCode() + "\nTeacher_Name: " + s.getTeacherName() + "\nSubject: " + s.getName());
                            foundAlert.showAndWait();
                            break;
                        }
                    }


                } else {
                    Alert notFoundAlert = new Alert(Alert.AlertType.WARNING);
                    notFoundAlert.setTitle("Search Result");
                    notFoundAlert.setHeaderText("Item Not Found");
                    notFoundAlert.setContentText("Item with ID " + id + " does not exist!");
                    notFoundAlert.showAndWait();
                }

            } catch (Exception e) {
                Alert errorAlert = new Alert(Alert.AlertType.ERROR);
                errorAlert.setTitle("Input Error");
                errorAlert.setHeaderText("Invalid Input");
                errorAlert.setContentText("Please enter a valid numeric ID");
                errorAlert.showAndWait();
            }
        });

        searchButtonByName.setOnAction(ActionEvent -> {

            try {
                String name = searchField.getText();
                String resultSt = searchStudents.searchStudentByName(datast, name);
                String resultTe = searchTeachers.searchTeacherByName(datatu, name);
                String resultSj = searchSubject.searchSubjectByName(datasu, name);

                if (resultSt != null) {
                    for (Students s : datast) {
                        if (s.getName().equals(name)) {
                            Alert foundAlert = new Alert(Alert.AlertType.INFORMATION);
                            foundAlert.setTitle("Search Result");
                            foundAlert.setHeaderText("Student Found");
                            foundAlert.setContentText("ID: " + s.getId() + "\nName: " + s.getName() + "\nLevel: " + s.getLevel());
                            foundAlert.showAndWait();
                            break;
                        }
                    }
                } else if (resultTe != null) {
                    for (Teachers t : datatu) {
                        if (t.getName().equals(name)) {
                            Alert foundAlert = new Alert(Alert.AlertType.INFORMATION);
                            foundAlert.setTitle("Search Result");
                            foundAlert.setHeaderText("Teacher Found");
                            foundAlert.setContentText("ID: " + t.getId() + "\nName: " + t.getName() + "\nSubject: " + t.getSubject() + "\nSalary: " + t.getSalary());
                            foundAlert.showAndWait();
                            break;
                        }
                    }
                } else if (resultSj != null) {
                    for (Subjects s : datasu) {
                        if (s.getName().equals(name)) {
                            Alert foundAlert = new Alert(Alert.AlertType.INFORMATION);
                            foundAlert.setTitle("Search Result");
                            foundAlert.setHeaderText("Subject Found");
                            foundAlert.setContentText("Code: " + s.getCode() + "\nTeacher_Name: " + s.getTeacherName() + "\nSubject: " + s.getName());
                            foundAlert.showAndWait();
                            break;
                        }
                    }
                } else {
                    Alert notFoundAlert = new Alert(Alert.AlertType.WARNING);
                    notFoundAlert.setTitle("Search Result");
                    notFoundAlert.setHeaderText("Item Not Found");
                    notFoundAlert.setContentText("Item with Name " + name + " does not exist!");
                    notFoundAlert.showAndWait();
                }

            } catch (Exception e) {
                Alert errorAlert = new Alert(Alert.AlertType.ERROR);
                errorAlert.setTitle("Input Error");
                errorAlert.setHeaderText("Invalid Input");
                errorAlert.setContentText("Please enter a valid Name ");
                errorAlert.showAndWait();
            }
        });

    }


    public void show() throws SQLException {
        datast = FXCollections.observableArrayList();
        datatu = FXCollections.observableArrayList();
        datasu = FXCollections.observableArrayList();

        conn = DB.DBConnection();

        pst1 = conn.prepareStatement("select * from Students");
        res1 = pst1.executeQuery();

        pst2 = conn.prepareStatement("select * from Teachers");
        res2 = pst2.executeQuery();

        pst3 = conn.prepareStatement("select * from Subjects");
        res3 = pst3.executeQuery();

        while (res1.next()) {
            datast.add(new Students(res1.getInt(1), res1.getString(2), res1.getString(3), res1.getString(4), res1.getString(5), res1.getString(6)));
        }
        while (res2.next()) {
            datatu.add(new Teachers(res2.getInt(1), res2.getString(2), res2.getString(3), res2.getString(4), res2.getString(5), res2.getDouble(6), res2.getString(7)));
        }
        while (res3.next()) {
            String nameTeacher = res3.getString(3);
            Teachers teacher = new Teachers(nameTeacher);
            datasu.add(new Subjects(res3.getInt(1), res3.getString(2), teacher));
        }

        pst1.close();
        pst2.close();
        pst3.close();
        conn.close();

        st.setItems(datast);
        tu.setItems(datatu);
        su.setItems(datasu);
    }


    public void addStudents(Students student) throws ClassNotFoundException, SQLException {


        int id = student.getId();
        String name = student.getName();
        String level = student.getLevel();
        String address = student.getAddress();
        String phoneNumber = student.getNum();
        String shift = student.getShift();

        //data = FXCollections.observableArrayList();
        Connection connection = DB.DBConnection();


        String sql = "INSERT INTO Students  VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, id);
        preparedStatement.setString(2, name);
        preparedStatement.setString(3, level);
        preparedStatement.setString(4, address);
        preparedStatement.setString(5, phoneNumber);
        preparedStatement.setString(6, shift);


        int i = preparedStatement.executeUpdate();

        if (i == 1) {
            System.out.println("Data Inserted Successfully");
        } else {
            System.out.println("Data Failed Inserted");
        }
        preparedStatement.close();
        connection.close();
        show();


    }

    public void deleteStudents(Students student) throws ClassNotFoundException, SQLException {


        int id = student.getId();


        //data = FXCollections.observableArrayList();
        Connection connection = DB.DBConnection();


        String sql = "DELETE FROM Students WHERE id = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, id);


        int i = preparedStatement.executeUpdate();

        if (i == 1) {
            System.out.println("Data Deleted Successfully");
        } else {
            System.out.println("Data Failed Deleted");
        }
        preparedStatement.close();
        connection.close();
        show();


    }

    public void addTeacher(Teachers teachers) throws ClassNotFoundException, SQLException {


        int id = teachers.getId();
        String name = teachers.getName();
        String subject = teachers.getSubject();
        String address = teachers.getAddress();
        String phoneNumber = teachers.getNum();
        double salary = teachers.getSalary();
        String shift = teachers.getShift();

        //data = FXCollections.observableArrayList();
        Connection connection = DB.DBConnection();


        String sql = "INSERT INTO Teachers  VALUES (?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, id);
        preparedStatement.setString(2, name);
        preparedStatement.setString(3, subject);
        preparedStatement.setString(4, address);
        preparedStatement.setString(5, phoneNumber);
        preparedStatement.setDouble(6, salary);
        preparedStatement.setString(7, shift);


        int i = preparedStatement.executeUpdate();

        if (i == 1) {
            System.out.println("Data Inserted Successfully");
        } else {
            System.out.println("Data Failed Inserted");
        }
        preparedStatement.close();
        connection.close();
        show();


    }

    public void deleteTeachers(Teachers teacher) throws ClassNotFoundException, SQLException {


        int id = teacher.getId();


        //data = FXCollections.observableArrayList();
        Connection connection = DB.DBConnection();


        String sql = "DELETE FROM TEACHERS WHERE id = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, id);


        int i = preparedStatement.executeUpdate();

        if (i == 1) {
            System.out.println("Data Deleted Successfully");
        } else {
            System.out.println("Data Failed Deleted");
        }
        preparedStatement.close();
        connection.close();
        show();


    }

    public void addSubjects(Subjects subjects) throws ClassNotFoundException, SQLException {


        int code = subjects.getCode();
        String name = subjects.getName();
        String teacher_Name = subjects.getTeacherName();


        Connection connection = DB.DBConnection();


        String sql = "INSERT INTO Subjects  VALUES (?, ?, ?)";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, code);
        preparedStatement.setString(2, name);
        preparedStatement.setString(3, teacher_Name);


        int i = preparedStatement.executeUpdate();

        if (i == 1) {
            System.out.println("Data Inserted Successfully");
        } else {
            System.out.println("Data Failed Inserted");
        }
        preparedStatement.close();
        connection.close();
        show();


    }

    public void deleteSubject(Subjects subject) throws ClassNotFoundException, SQLException {


        int code = subject.getCode();


        //data = FXCollections.observableArrayList();
        Connection connection = DB.DBConnection();


        String sql = "DELETE FROM SUBJECTS WHERE code = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, code);


        int i = preparedStatement.executeUpdate();

        if (i == 1) {
            System.out.println("Data Deleted Successfully");
        } else {
            System.out.println("Data Failed Deleted");
        }
        preparedStatement.close();
        connection.close();
        show();


    }


    public static void main(String[] args) throws Exception {
        try {

            launch(args);
        } catch (Exception e) {
            System.out.println(e.getMessage() + " ");
        }
    }


}
