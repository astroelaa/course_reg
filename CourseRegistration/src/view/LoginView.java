package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginView {

    public static void show(Stage stage) {
        Label title = new Label("Course Registration");
        title.getStyleClass().add("title");
        Label subtitle = new Label("Sign in to manage students, courses & enrollments");
        subtitle.getStyleClass().add("subtitle");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setMaxWidth(260);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(260);

        Button loginButton = new Button("Login");
        loginButton.setPrefWidth(260);
        loginButton.setDefaultButton(true);

        Label messageLabel = new Label();
        messageLabel.getStyleClass().add("error-label");

        loginButton.setOnAction(e -> {
            String user = usernameField.getText().trim();
            String pass = passwordField.getText();
            boolean valid = !user.isEmpty() && !pass.isEmpty()
                    && UIHelper.count("SELECT COUNT(*) FROM users WHERE username = ? AND password = ?", user, pass) > 0;
            if (valid) {
                DashboardView.show(stage, user);
            } else {
                messageLabel.setText("Invalid username or password");
            }
        });

        VBox card = new VBox(14, title, subtitle, usernameField, passwordField, loginButton, messageLabel);
        card.getStyleClass().add("card");
        card.setAlignment(Pos.CENTER);
        card.setMaxWidth(360);

        VBox root = new VBox(card);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));

        UIHelper.showScene(stage, root, "Login", 480, 420);
    }
}
