package view;

import java.sql.Date;
import java.time.LocalDate;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Course;
import model.Student;

public class RegisterView {

    public static void show(Stage stage, String username) {
        Label title = new Label("Register Course");
        title.getStyleClass().add("title");

        ComboBox<Student> studentBox = new ComboBox<>(FXCollections.observableArrayList(UIHelper.loadStudents()));
        studentBox.setPromptText("Choose student");
        studentBox.setPrefWidth(280);

        ComboBox<Course> courseBox = new ComboBox<>(FXCollections.observableArrayList(UIHelper.loadCourses()));
        courseBox.setPromptText("Choose course");
        courseBox.setPrefWidth(280);

        RadioButton fall = new RadioButton("Fall");
        RadioButton spring = new RadioButton("Spring");
        RadioButton summer = new RadioButton("Summer");
        ToggleGroup group = new ToggleGroup();
        fall.setToggleGroup(group);
        spring.setToggleGroup(group);
        summer.setToggleGroup(group);
        fall.setSelected(true);

        DatePicker datePicker = new DatePicker(LocalDate.now());

        GridPane form = new GridPane();
        form.setHgap(15);
        form.setVgap(15);
        form.addRow(0, new Label("Student:"), studentBox);
        form.addRow(1, new Label("Course:"), courseBox);
        form.addRow(2, new Label("Semester:"), new HBox(15, fall, spring, summer));
        form.addRow(3, new Label("Date:"), datePicker);
        form.setAlignment(Pos.CENTER);

        Button registerBtn = new Button("Register");
        Button backBtn = new Button("Back");
        backBtn.getStyleClass().add("secondary-button");
        registerBtn.setPrefWidth(120);
        backBtn.setPrefWidth(120);

        registerBtn.setOnAction(e -> register(
                studentBox.getValue(),
                courseBox.getValue(),
                ((RadioButton) group.getSelectedToggle()).getText(),
                datePicker.getValue()));
        backBtn.setOnAction(e -> DashboardView.show(stage, username));

        HBox buttons = new HBox(15, registerBtn, backBtn);
        buttons.setAlignment(Pos.CENTER);

        VBox card = new VBox(20, form, buttons);
        card.getStyleClass().add("card");
        card.setAlignment(Pos.CENTER);
        card.setMaxWidth(460);

        VBox root = new VBox(20, title, card);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));

        UIHelper.showScene(stage, root, "Register Course", 580, 500);
    }

    public static void register(Student s, Course c, String semester, LocalDate date) {
        if (s == null || c == null || date == null) {
            UIHelper.showError("Please fill all fields");
            return;
        }
        if (UIHelper.count("SELECT COUNT(*) FROM registrations WHERE student_id=? AND course_id=? AND semester=?",
                s.getId(), c.getId(), semester) > 0) {
            UIHelper.showAlert(Alert.AlertType.WARNING, "Already registered",
                    s.getName() + " is already registered in " + c.getCode() + " for " + semester);
            return;
        }
        if (UIHelper.count("SELECT COUNT(*) FROM registrations WHERE course_id=? AND semester=?",
                c.getId(), semester) >= c.getCapacity()) {
            UIHelper.showAlert(Alert.AlertType.WARNING, "Course full",
                    c.getCode() + " reached its capacity (" + c.getCapacity() + ") for " + semester);
            return;
        }
        if (UIHelper.exec("INSERT INTO registrations (id, student_id, course_id, semester, reg_date) VALUES (registrations_seq.NEXTVAL, ?, ?, ?, ?)",
                s.getId(), c.getId(), semester, Date.valueOf(date))) {
            UIHelper.showAlert(Alert.AlertType.INFORMATION, "Success", "Registration completed successfully");
        }
    }
}
