package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DashboardView {

    public static Button makeButton(String text, Runnable action) {
        Button b = new Button(text);
        b.getStyleClass().add("dash-button");
        b.setPrefWidth(280);
        b.setMinHeight(45);
        b.setOnAction(e -> action.run());
        return b;
    }

    public static void show(Stage stage, String username) {
        Label title = new Label("Dashboard");
        title.getStyleClass().add("title");
        Label welcome = new Label("Welcome, " + username);
        welcome.getStyleClass().add("subtitle");

        Button logoutBtn = makeButton("Logout", () -> LoginView.show(stage));
        logoutBtn.getStyleClass().add("logout-button");

        VBox card = new VBox(12, title, welcome,
                makeButton("Students", () -> StudentsView.show(stage, username)),
                makeButton("Courses", () -> CoursesView.show(stage, username)),
                makeButton("Register Course", () -> RegisterView.show(stage, username)),
                makeButton("Student Registrations", () -> RecordsView.show(stage, username)),
                makeButton("Reports / Search", () -> ReportsView.show(stage, username)),
                logoutBtn);
        card.getStyleClass().add("card");
        card.setAlignment(Pos.CENTER);
        card.setMaxWidth(360);

        VBox root = new VBox(card);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));

        UIHelper.showScene(stage, root, "Dashboard", 480, 620);
    }
}
