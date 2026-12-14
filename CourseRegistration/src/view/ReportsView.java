package view;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.CourseStat;
import model.Student;

public class ReportsView {

    public static TableView<CourseStat> statsTable;
    public static TableView<Student> studentTable;
    public static CheckBox onlyAvailable;

    public static void show(Stage stage, String username) {
        Label title = new Label("Reports / Search");
        title.getStyleClass().add("title");

        statsTable = new TableView<>();
        statsTable.getColumns().add(UIHelper.col("Code", "code"));
        statsTable.getColumns().add(UIHelper.col("Title", "title"));
        statsTable.getColumns().add(UIHelper.col("Capacity", "capacity"));
        statsTable.getColumns().add(UIHelper.col("Registered", "registered"));
        statsTable.getColumns().add(UIHelper.col("Available", "available"));
        statsTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);

        onlyAvailable = new CheckBox("Show only courses with available seats");
        onlyAvailable.setOnAction(e -> loadStats());

        VBox statsBox = new VBox(10, onlyAvailable, statsTable);
        statsBox.setPadding(new Insets(10));
        Tab statsTab = new Tab("Course Statistics", statsBox);
        statsTab.setClosable(false);

        TextField searchField = new TextField();
        searchField.setPromptText("Search student by name");
        searchField.setPrefWidth(300);
        Button searchBtn = new Button("Search");

        studentTable = new TableView<>();
        studentTable.getColumns().add(UIHelper.col("ID", "id"));
        studentTable.getColumns().add(UIHelper.col("Name", "name"));
        studentTable.getColumns().add(UIHelper.col("Email", "email"));
        studentTable.getColumns().add(UIHelper.col("Major", "major"));
        studentTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);

        searchBtn.setOnAction(e -> searchStudents(searchField.getText().trim()));
        searchField.setOnAction(e -> searchStudents(searchField.getText().trim()));

        HBox searchBar = new HBox(10, searchField, searchBtn);
        searchBar.setAlignment(Pos.CENTER_LEFT);
        VBox searchBox = new VBox(10, searchBar, studentTable);
        searchBox.setPadding(new Insets(10));
        Tab searchTab = new Tab("Search Students", searchBox);
        searchTab.setClosable(false);

        Button backBtn = new Button("Back");
        backBtn.getStyleClass().add("secondary-button");
        backBtn.setOnAction(e -> DashboardView.show(stage, username));

        VBox root = new VBox(15, title, new TabPane(statsTab, searchTab), backBtn);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(20));

        UIHelper.showScene(stage, root, "Reports / Search", 800, 600);
        loadStats();
        searchStudents("");
    }

    public static void loadStats() {
        String sql = "SELECT c.code, c.title, c.capacity, COUNT(r.id) AS registered "
                + "FROM courses c LEFT JOIN registrations r ON r.course_id = c.id "
                + "GROUP BY c.code, c.title, c.capacity "
                + (onlyAvailable.isSelected() ? "HAVING COUNT(r.id) < c.capacity " : "")
                + "ORDER BY c.code";
        statsTable.setItems(FXCollections.observableArrayList(
                UIHelper.query(sql, rs -> new CourseStat(
                        rs.getString("code"), rs.getString("title"),
                        rs.getInt("capacity"), rs.getInt("registered")))));
    }

    public static void searchStudents(String text) {
        String sql = "SELECT id, name, email, phone, major FROM students WHERE UPPER(name) LIKE ? ORDER BY id";
        studentTable.setItems(FXCollections.observableArrayList(
                UIHelper.query(sql, rs -> new Student(
                        rs.getInt("id"), rs.getString("name"),
                        rs.getString("email"), rs.getString("phone"), rs.getString("major")),
                        "%" + text.toUpperCase() + "%")));
    }
}
