package view;

import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.Course;
import model.Student;

public class UIHelper {

    @FunctionalInterface
    public interface RowMapper<T> {
        T map(ResultSet rs) throws Exception;
    }

    public static void showScene(Stage stage, Parent root, String title, double w, double h) {
        Scene scene = new Scene(root, w, h);
        scene.getStylesheets().add(UIHelper.class.getResource("style.css").toExternalForm());
        stage.setTitle(title);
        stage.setScene(scene);
        stage.show();
    }

    public static <S, T> TableColumn<S, T> col(String title, String property) {
        TableColumn<S, T> column = new TableColumn<>(title);
        column.setCellValueFactory(new PropertyValueFactory<>(property));
        return column;
    }

    public static void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    public static void showError(String msg) {
        showAlert(Alert.AlertType.ERROR, "Error", msg);
    }

    public static boolean confirm(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, msg, ButtonType.YES, ButtonType.NO);
        alert.setTitle(title);
        alert.setHeaderText(null);
        return alert.showAndWait().orElse(ButtonType.NO) == ButtonType.YES;
    }

    public static PreparedStatement prepare(Connection con, String sql, Object... params) throws Exception {
        PreparedStatement ps = con.prepareStatement(sql);
        for (int i = 0; i < params.length; i++) {
            ps.setObject(i + 1, params[i]);
        }
        return ps;
    }

    public static boolean exec(String sql, Object... params) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = prepare(con, sql, params)) {
            ps.executeUpdate();
            return true;
        } catch (Exception ex) {
            showError(ex.getMessage());
            return false;
        }
    }

    public static <T> List<T> query(String sql, RowMapper<T> mapper, Object... params) {
        List<T> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = prepare(con, sql, params);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapper.map(rs));
            }
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
        return list;
    }

    public static int count(String sql, Object... params) {
        List<Integer> res = query(sql, rs -> rs.getInt(1), params);
        return res.isEmpty() ? 0 : res.get(0);
    }

    public static List<Student> loadStudents() {
        return query("SELECT id, name, email, phone, major FROM students ORDER BY id",
                rs -> new Student(rs.getInt("id"), rs.getString("name"),
                        rs.getString("email"), rs.getString("phone"), rs.getString("major")));
    }

    public static List<Course> loadCourses() {
        return query("SELECT id, code, title, credit_hours, instructor, capacity FROM courses ORDER BY id",
                rs -> new Course(rs.getInt("id"), rs.getString("code"), rs.getString("title"),
                        rs.getInt("credit_hours"), rs.getString("instructor"), rs.getInt("capacity")));
    }
}
