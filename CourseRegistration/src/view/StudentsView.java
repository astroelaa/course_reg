package view;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Student;

public class StudentsView {

    public static TableView<Student> table;
    public static TextField nameField, emailField, phoneField;
    public static ComboBox<String> majorBox;

    public static void show(Stage stage, String username) {
        Label title = new Label("Students");
        title.getStyleClass().add("title");

        table = new TableView<>();
        table.getColumns().add(UIHelper.col("ID", "id"));
        table.getColumns().add(UIHelper.col("Name", "name"));
        table.getColumns().add(UIHelper.col("Email", "email"));
        table.getColumns().add(UIHelper.col("Phone", "phone"));
        table.getColumns().add(UIHelper.col("Major", "major"));
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.setPrefHeight(250);

        nameField = new TextField();
        emailField = new TextField();
        phoneField = new TextField();
        majorBox = new ComboBox<>(FXCollections.observableArrayList(
                "Computer Science", "Mathematics", "Physics", "Chemistry", "Biology"));
        majorBox.setPrefWidth(200);

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.addRow(0, new Label("Name:"), nameField);
        form.addRow(1, new Label("Email:"), emailField);
        form.addRow(2, new Label("Phone:"), phoneField);
        form.addRow(3, new Label("Major:"), majorBox);
        form.setAlignment(Pos.CENTER);

        Button addBtn = new Button("Add");
        Button updateBtn = new Button("Update");
        Button deleteBtn = new Button("Delete");
        Button clearBtn = new Button("Clear");
        Button backBtn = new Button("Back");
        deleteBtn.getStyleClass().add("logout-button");
        clearBtn.getStyleClass().add("secondary-button");
        backBtn.getStyleClass().add("secondary-button");

        addBtn.setOnAction(e -> saveStudent(null));
        updateBtn.setOnAction(e -> {
            Student s = table.getSelectionModel().getSelectedItem();
            if (s != null) saveStudent(s.getId());
            else UIHelper.showError("Select a student first");
        });
        deleteBtn.setOnAction(e -> deleteStudent());
        clearBtn.setOnAction(e -> clearForm());
        backBtn.setOnAction(e -> DashboardView.show(stage, username));

        HBox buttons = new HBox(10, addBtn, updateBtn, deleteBtn, clearBtn, backBtn);
        buttons.setAlignment(Pos.CENTER);

        table.getSelectionModel().selectedItemProperty().addListener((obs, old, s) -> {
            if (s != null) {
                nameField.setText(s.getName());
                emailField.setText(s.getEmail());
                phoneField.setText(s.getPhone());
                majorBox.setValue(s.getMajor());
            }
        });

        VBox formCard = new VBox(15, form, buttons);
        formCard.getStyleClass().add("card");
        formCard.setAlignment(Pos.CENTER);

        VBox root = new VBox(15, title, table, formCard);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(20));

        UIHelper.showScene(stage, root, "Students", 720, 640);
        refresh();
    }

    public static void refresh() {
        table.setItems(FXCollections.observableArrayList(UIHelper.loadStudents()));
    }

    public static void saveStudent(Integer id) {
        if (nameField.getText().trim().isEmpty()) {
            UIHelper.showError("Name is required");
            return;
        }
        boolean ok = id == null
                ? UIHelper.exec("INSERT INTO students (id, name, email, phone, major) VALUES (students_seq.NEXTVAL, ?, ?, ?, ?)",
                        nameField.getText().trim(), emailField.getText().trim(), phoneField.getText().trim(), majorBox.getValue())
                : UIHelper.exec("UPDATE students SET name=?, email=?, phone=?, major=? WHERE id=?",
                        nameField.getText().trim(), emailField.getText().trim(), phoneField.getText().trim(), majorBox.getValue(), id);
        if (ok) {
            clearForm();
            refresh();
        }
    }

    public static void deleteStudent() {
        Student s = table.getSelectionModel().getSelectedItem();
        if (s == null) {
            UIHelper.showError("Select a student first");
            return;
        }
        if (UIHelper.confirm("Confirm Delete", "Delete student \"" + s.getName() + "\" and all their registrations?")
                && UIHelper.exec("DELETE FROM students WHERE id=?", s.getId())) {
            clearForm();
            refresh();
        }
    }

    public static void clearForm() {
        nameField.clear();
        emailField.clear();
        phoneField.clear();
        majorBox.setValue(null);
        table.getSelectionModel().clearSelection();
    }
}
