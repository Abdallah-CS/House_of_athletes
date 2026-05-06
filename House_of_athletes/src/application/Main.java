package application;

import java.io.FileNotFoundException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Properties;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Main extends Application {// define a main class.

	private String dbURL;
	private static String dbUsername = "root";
	private static String dbPassword = "12345";
	private static String URL = "127.0.0.1";
	private static String port = "3306";
	private static String dbName = "House_of_athletes";
	private static Connection con;

	public static void main(String[] args) throws SQLException, ClassNotFoundException {

		launch(args);
	}

	@Override
	public void start(Stage stage) throws Exception {// define a start function.

		Parent root = FXMLLoader.load(getClass().getResource("UI.fxml"));
		Scene scene = new Scene(root, 1400, 750);
		stage.setScene(scene);
		stage.setTitle("My First JavaFX App");
		stage.show();

	}

}
