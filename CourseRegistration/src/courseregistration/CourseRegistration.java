/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package courseregistration;

import javafx.application.Application;
import javafx.stage.Stage;
import view.LoginView;

public class CourseRegistration extends Application {

    @Override
    public void start(Stage primaryStage) {
        LoginView.show(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}