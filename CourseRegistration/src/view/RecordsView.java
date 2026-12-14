package view;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Registration;
import model.Student;

public class RecordsView {

    public static TableView<Registration> table;
    public static ComboBox<Student> studentBox;

    public static void show(Stage stage, String username) {
        Label title = new Label("Student Registrations");
        title.getStyleClass().add("title");

        table = new TableView<>();
        table.getColumns().add(UIHelper.col("ID", "id"));
        table.getColumns().add(UIHelper.col("Student", "studentName"));
        table.getColumns().add(UIHelper.col("Code", "courseCode"));
        table.getColumns().add(UIHelper.col("Course", "courseTitle"));
        table.getColumns().add(UIHelper.col("Semester", "semester"));
        table.getColumns().add(UIHelper.col("Date", "regDate"));
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.setPrefHeight(300);

        studentBox = new ComboBox<>(FXCollections.observableArrayList(UIHelper.loadStudents()));
        studentBox.setPromptText("Choose student");
        studentBox.setPrefWidth(250);

        Button filterBtn = new Button("Show");
        Button allBtn = new Button("Show All");
        Button dropBtn = new Button("Drop");
        Button backBtn = new Button("Back");
        dropBtn.getStyleClass().add("logout-button");
        backBtn.getStyleClass().add("secondary-button");

        filterBtn.setOnAction(e -> {
            Student s = studentBox.getValue();
            if (s != null) loadRegistrations(s.getId());
            else UIHelper.showError("Choose a student first");
        });
        allBtn.setOnAction(e -> {
            studentBox.setValue(null);
            loadRegistrations(0);
        });
        dropBtn.setOnAction(e -> dropRegistration());
        backBtn.setOnAction(e -> DashboardView.show(stage, username));

        HBox filterBar = new HBox(10, new Label("Student:"), studentBox, filterBtn, allBtn);
        filterBar.setAlignment(Pos.CENTER);

        HBox buttons = new HBox(10, dropBtn, backBtn);
        buttons.setAlignment(Pos.CENTER);

        VBox root = new VBox(15, title, filterBar, table, buttons);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(20));

        UIHelper.showScene(stage, root, "Student Registrations", 800, 600);
        loadRegistrations(0);
    }

    public static void loadRegistrations(int studentId) {
        String sql = "SELECT r.id, s.name, c.code, c.title, r.semester, "
                + "TO_CHAR(r.reg_date, 'YYYY-MM-DD') AS reg_date "
                + "FROM registrations r "
                + "JOIN students s ON r.student_id = s.id "
                + "JOIN courses c ON r.course_id = c.id "
                + (studentId > 0 ? "WHERE s.id = ? " : "")
                + "ORDER BY r.id";
        Object[] params = studentId > 0 ? new Object[]{studentId} : new Object[]{};
        table.setItems(FXCollections.observableArrayList(
                UIHelper.query(sql, rs -> new Registration(
                        rs.getInt("id"), rs.getString("name"), rs.getString("code"),
                        rs.getString("title"), rs.getString("semester"), rs.getString("reg_date")),
                        params)));
    }

    public static void dropRegistration() {
        Registration r = table.getSelectionModel().getSelectedItem();
        if (r == null) {
            UIHelper.showError("Select a registration first");
            return;
        }
        if (UIHelper.confirm("Confirm Drop", "Drop " + r.getCourseCode() + " for " + r.getStudentName() + "?")
                && UIHelper.exec("DELETE FROM registrations WHERE id=?", r.getId())) {
            Student s = studentBox.getValue();
            loadRegistrations(s == null ? 0 : s.getId());
        }
    }
}
