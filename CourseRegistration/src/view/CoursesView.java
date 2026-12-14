package view;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Course;

public class CoursesView {

    public static TableView<Course> table;
    public static TextField codeField, titleField, instructorField;
    public static Spinner<Integer> hoursSpinner, capacitySpinner;

    public static void show(Stage stage, String username) {
        Label title = new Label("Courses");
        title.getStyleClass().add("title");

        table = new TableView<>();
        table.getColumns().add(UIHelper.col("ID", "id"));
        table.getColumns().add(UIHelper.col("Code", "code"));
        table.getColumns().add(UIHelper.col("Title", "title"));
        table.getColumns().add(UIHelper.col("Hours", "creditHours"));
        table.getColumns().add(UIHelper.col("Instructor", "instructor"));
        table.getColumns().add(UIHelper.col("Capacity", "capacity"));
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.setPrefHeight(250);

        codeField = new TextField();
        titleField = new TextField();
        hoursSpinner = new Spinner<>(1, 6, 3);
        instructorField = new TextField();
        capacitySpinner = new Spinner<>(1, 200, 30);

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.addRow(0, new Label("Code:"), codeField);
        form.addRow(1, new Label("Title:"), titleField);
        form.addRow(2, new Label("Credit Hours:"), hoursSpinner);
        form.addRow(3, new Label("Instructor:"), instructorField);
        form.addRow(4, new Label("Capacity:"), capacitySpinner);
        form.setAlignment(Pos.CENTER);

        Button addBtn = new Button("Add");
        Button updateBtn = new Button("Update");
        Button deleteBtn = new Button("Delete");
        Button clearBtn = new Button("Clear");
        Button backBtn = new Button("Back");
        deleteBtn.getStyleClass().add("logout-button");
        clearBtn.getStyleClass().add("secondary-button");
        backBtn.getStyleClass().add("secondary-button");

        addBtn.setOnAction(e -> saveCourse(null));
        updateBtn.setOnAction(e -> {
            Course c = table.getSelectionModel().getSelectedItem();
            if (c != null) saveCourse(c.getId());
            else UIHelper.showError("Select a course first");
        });
        deleteBtn.setOnAction(e -> deleteCourse());
        clearBtn.setOnAction(e -> clearForm());
        backBtn.setOnAction(e -> DashboardView.show(stage, username));

        HBox buttons = new HBox(10, addBtn, updateBtn, deleteBtn, clearBtn, backBtn);
        buttons.setAlignment(Pos.CENTER);

        table.getSelectionModel().selectedItemProperty().addListener((obs, old, c) -> {
            if (c != null) {
                codeField.setText(c.getCode());
                titleField.setText(c.getTitle());
                hoursSpinner.getValueFactory().setValue(c.getCreditHours());
                instructorField.setText(c.getInstructor());
                capacitySpinner.getValueFactory().setValue(c.getCapacity());
            }
        });

        VBox formCard = new VBox(15, form, buttons);
        formCard.getStyleClass().add("card");
        formCard.setAlignment(Pos.CENTER);

        VBox root = new VBox(15, title, table, formCard);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(20));

        UIHelper.showScene(stage, root, "Courses", 780, 680);
        refresh();
    }

    public static void refresh() {
        table.setItems(FXCollections.observableArrayList(UIHelper.loadCourses()));
    }

    public static void saveCourse(Integer id) {
        if (codeField.getText().trim().isEmpty() || titleField.getText().trim().isEmpty()) {
            UIHelper.showError("Code and Title are required");
            return;
        }
        boolean ok = id == null
                ? UIHelper.exec("INSERT INTO courses (id, code, title, credit_hours, instructor, capacity) VALUES (courses_seq.NEXTVAL, ?, ?, ?, ?, ?)",
                        codeField.getText().trim(), titleField.getText().trim(), hoursSpinner.getValue(),
                        instructorField.getText().trim(), capacitySpinner.getValue())
                : UIHelper.exec("UPDATE courses SET code=?, title=?, credit_hours=?, instructor=?, capacity=? WHERE id=?",
                        codeField.getText().trim(), titleField.getText().trim(), hoursSpinner.getValue(),
                        instructorField.getText().trim(), capacitySpinner.getValue(), id);
        if (ok) {
            clearForm();
            refresh();
        }
    }

    public static void deleteCourse() {
        Course c = table.getSelectionModel().getSelectedItem();
        if (c == null) {
            UIHelper.showError("Select a course first");
            return;
        }
        if (UIHelper.confirm("Confirm Delete", "Delete course \"" + c.getCode() + " - " + c.getTitle() + "\"?")
                && UIHelper.exec("DELETE FROM courses WHERE id=?", c.getId())) {
            clearForm();
            refresh();
        }
    }

    public static void clearForm() {
        codeField.clear();
        titleField.clear();
        hoursSpinner.getValueFactory().setValue(3);
        instructorField.clear();
        capacitySpinner.getValueFactory().setValue(30);
        table.getSelectionModel().clearSelection();
    }
}
