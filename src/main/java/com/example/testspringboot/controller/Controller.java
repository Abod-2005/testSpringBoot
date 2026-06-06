//Abd Al-Rhman Saleem Al Nawati
//120230777
package com.example.testspringboot.controller;


import com.example.testspringboot.models.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import com.example.testspringboot.models.Registration;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import com.example.testspringboot.models.Course;

public class Controller {

    //  للنافذه الاولي تبعت ال  Students
    @FXML
    private TableView<Student> table;
    @FXML
    private TableColumn<Student, Integer> colId;
    @FXML
    private TableColumn<Student, String> colName;
    @FXML
    private TableColumn<Student, String> colMajor;
    @FXML
    private TableColumn<Student, Double> colGrade;

    @FXML
    private TextField txtId, txtName, txtMajor, txtGrade;

    //  للنافذه الثانيه تبعت Registration

    @FXML
    private TableView<Registration> regTable;
    @FXML
    private TableColumn<Registration, Integer> colRegStudentId;
    @FXML
    private TableColumn<Registration, Integer> colRegCourseId;
    @FXML
    private TableColumn<Registration, String> colRegSemester;

    @FXML
    private TextField txtRegStudentId, txtRegCourseId, txtRegSemester;


    //  للنافذه ال 3 تبعت  Query (Q2)

    @FXML
    private TextArea txtQuery;
    @FXML
    private TableView<ObservableList<String>> queryTable;
    @FXML
    private Label lblQueryResult;

    //  ال  Database
    private EntityManager em;

    //  Initialization
    @FXML
    public void initialize() {
        try {
            EntityManagerFactory emf = Persistence.createEntityManagerFactory("StudentPU");
            this.em = emf.createEntityManager();

        } catch (Exception e) {
            e.printStackTrace();
        }

        // --- Student columns / Student ربط الأعمدة تبعت ال  ---
        colId.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("name"));
        colMajor.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("major"));
        colGrade.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("grade"));

        // --- Registration columns / Registration ربط الأعمدة تبعت ال  ---
        colRegStudentId.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("studentId"));
        colRegCourseId.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("courseId"));
        colRegSemester.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("semester"));

        // Click a student row → fill text fields
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, s) -> {
            if (s != null) {
                txtId.setText(String.valueOf(s.getId()));
                txtName.setText(s.getName());
                txtMajor.setText(s.getMajor());
                txtGrade.setText(String.valueOf(s.getGrade()));
            }
        });

        // Click a registration row → fill text fields
        regTable.getSelectionModel().selectedItemProperty().addListener((obs, old, r) -> {
            if (r != null) {
                txtRegStudentId.setText(String.valueOf(r.getStudentId()));
                txtRegCourseId.setText(String.valueOf(r.getCourseId()));
                txtRegSemester.setText(r.getSemester());
            }
        });

        loadStudents();
        loadRegistrations();
    }


    //  Q1a  – Add student
    @FXML
    public void addStudent() {
        try {
            Student s = new Student(Integer.parseInt(txtId.getText()), txtName.getText(), txtMajor.getText(), Double.parseDouble(txtGrade.getText()));
            em.getTransaction().begin();
            em.persist(s);
            em.getTransaction().commit();
            loadStudents();
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Student added successfully.");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Add failed: " + e.getMessage());
        }
    }


    //  Q1b  – Update student
    @FXML
    public void updateStudent() {
        try {
            Student s = new Student(Integer.parseInt(txtId.getText()), txtName.getText(), txtMajor.getText(), Double.parseDouble(txtGrade.getText()));
            em.getTransaction().begin();
            em.merge(s);
            em.getTransaction().commit();
            loadStudents();
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Student updated successfully.");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Update failed: " + e.getMessage());
        }
    }


    //  Q1c  – Delete student
    @FXML
    public void deleteStudent() {
        try {
            int id = Integer.parseInt(txtId.getText());
            Student s = em.find(Student.class, id);
            em.getTransaction().begin();
            em.remove(s);
            em.getTransaction().commit();
            loadStudents();
            loadRegistrations();
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Student deleted successfully.");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Delete failed: " + e.getMessage());
        }
    }


    //  Q1d  – Add registration
    @FXML
    public void addRegistration() {
        try {
            int studentId = Integer.parseInt(txtRegStudentId.getText());
            int courseId = Integer.parseInt(txtRegCourseId.getText());

            Student student = em.find(Student.class, studentId);
            Course course = em.find(Course.class, courseId);

            Registration r = new Registration(student, course, txtRegSemester.getText());
            em.getTransaction().begin();
            em.persist(r);
            em.getTransaction().commit();
            loadRegistrations();
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Registration added successfully.");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Registration failed: " + e.getMessage());
        }
    }

    //  Load helpers
    public void loadStudents() {
        ObservableList<Student> list = FXCollections.observableArrayList();
        list.addAll(em.createQuery("SELECT s FROM Student s", Student.class).getResultList());
        table.setItems(list);
    }

    public void loadRegistrations() {
        ObservableList<Registration> list = FXCollections.observableArrayList();
        list.addAll(em.createQuery("SELECT r FROM Registration r", Registration.class).getResultList());
        regTable.setItems(list);
    }

    //  Q2 – Run custom / predefined query
    @FXML
    public void runQuery() {
        String jpql = txtQuery.getText().trim();
        if (jpql.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Please enter a query.");
            return;
        }
        try {
            if (jpql.toUpperCase().startsWith("SELECT")) {
                var results = em.createQuery(jpql).getResultList();
                lblQueryResult.setText("Rows returned: " + results.size());
            } else {
                em.getTransaction().begin();
                int affected = em.createQuery(jpql).executeUpdate();
                em.getTransaction().commit();
                lblQueryResult.setText("Rows affected: " + affected);
                loadStudents();
                loadRegistrations();
                clearFields();
            }
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Query error: " + e.getMessage());
        }
    }

    @FXML
    public void queryAdvancedProgramming() {
        txtQuery.setText("SELECT s FROM Student s WHERE s.major = 'Advanced Programming'");
        runQuery();
    }

    @FXML
    public void queryExcellentStudents() {
        txtQuery.setText("SELECT s FROM Student s WHERE s.grade >= 90");
        runQuery();
    }

    @FXML
    public void queryPassStudents() {
        txtQuery.setText("SELECT s FROM Student s WHERE s.grade >= 60 ORDER BY s.name ASC");
        runQuery();
    }

    @FXML
    public void queryIncreaseSEGrades() {
        txtQuery.setText("UPDATE Student s SET s.grade = s.grade + 4 WHERE s.major = 'Software Engineering' AND s.grade < 70");
        runQuery();
    }


    private void showAlert(Alert.AlertType type, String msg) {
        Alert alert = new Alert(type, msg, ButtonType.OK);
        alert.showAndWait();
    }
    private void clearFields() {
        // تفريغ حقول الطالب
        txtId.clear();
        txtName.clear();
        txtMajor.clear();
        txtGrade.clear();

        // تفريغ حقول التسجيل
        txtRegStudentId.clear();
        txtRegCourseId.clear();
        txtRegSemester.clear();

        // إلغاء تحديد السطور من الجداول لتهيئة الواجهة من جديد
        table.getSelectionModel().clearSelection();
        regTable.getSelectionModel().clearSelection();
    }
}