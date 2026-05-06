package application;

import java.util.Optional;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;

public class to_show_Alert {// define a to show alert class.

	public static void Error_Alert(String title, String message) {// define a error function.

		Alert alert = new Alert(AlertType.ERROR);
		alert.setTitle(title);
		alert.setHeaderText("error happen please be more foucse");
		alert.setContentText(message);
		alert.showAndWait();
	}

	public static void Warniing_Alert(String title, String message) {// define a warning function.

		Alert alert = new Alert(AlertType.WARNING);
		alert.setTitle(title);
		alert.setHeaderText("warning happen please be more foucse");
		alert.setContentText(message);
		alert.showAndWait();
	}

	public static void Information_Alert(String title, String message) {// define a information function.

		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle(title);
		alert.setHeaderText("you are in the correct way ");
		alert.setContentText(message);
		alert.showAndWait();
	}

	public static ButtonType conformtion_Alert(String title, String message) {// define a conformation alert.

		Alert alert = new Alert(AlertType.CONFIRMATION);
		alert.setTitle(title);
		alert.setHeaderText(" are you sure ");
		alert.setContentText(message);
		Optional<ButtonType> result = alert.showAndWait();
		return result.orElse(ButtonType.CANCEL);
	}

}
