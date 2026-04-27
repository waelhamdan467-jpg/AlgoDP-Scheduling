package application;

/*
 * The Delete Task class displays a JavaFX window containing the task data after it has been selected from the table 
 * and allows the user to delete the task data from the system (name, time, and value).
 *  The changes are then displayed in the table view.
 * */
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class DeleteTask {

	Color color = Color.web("#CEE1F2");

	// method display an page to deleted when specified
	public Stage DeleteTask(Task taskupd) {
		Stage stage = new Stage();

		BorderPane root = new BorderPane();
		root.setPadding(new Insets(20));

		Label ltaskname = new Label("Task Name :");
		ltaskname.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
		ltaskname.setMinWidth(150);
		TextField ttaskname = new TextField(taskupd.getName());
		ttaskname.setEditable(false);
		ttaskname.setPromptText("Task Name");
		HBox h1 = new HBox(10, ltaskname, ttaskname);
		h1.setAlignment(Pos.CENTER_LEFT);

		Label ltime = new Label("Time Required :");
		ltime.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
		ltime.setMinWidth(150);
		TextField ttime = new TextField(String.valueOf(taskupd.getTime()));
		ttime.setEditable(false);
		ttime.setPromptText("Time");
		HBox h2 = new HBox(10, ltime, ttime);
		h2.setAlignment(Pos.CENTER_LEFT);

		Label lvalue = new Label("Productivity Value :");
		lvalue.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
		lvalue.setMinWidth(150);
		TextField tvalue = new TextField(String.valueOf(taskupd.getValue()));
		tvalue.setEditable(false);
		tvalue.setPromptText("Value");
		HBox h3 = new HBox(10, lvalue, tvalue);
		h3.setAlignment(Pos.CENTER_LEFT);

		VBox vaddtask = new VBox(15);
		vaddtask.getChildren().addAll(h1, h2, h3);
		vaddtask.setPadding(new Insets(10));

		Button delete = new Button("Delete");
		Button cancel = new Button("Cancel");

		// Action to Delete task
		delete.setOnAction(e -> {

			Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
			confirmAlert.setTitle("Confirm Delete");
			confirmAlert.setHeaderText(null);
			confirmAlert.setContentText("Are you sure to Delete this Task ?");

			confirmAlert.showAndWait().ifPresent(ok -> {
				if (ok == ButtonType.OK) {

					HomeScene.tasklist.remove(taskupd);
					HomeScene.arrtask.delete(taskupd);
					HomeScene.tasktable.refresh();

					stage.close();
					displayAlert1("Success", "The Task is deleted successfully");
				}
			});

		});

		// Action to close the scene
		cancel.setOnAction(e -> {
			stage.close();
		});

		HBox haddtask = new HBox(10);
		haddtask.getChildren().addAll(delete, cancel);
		haddtask.setPadding(new Insets(20, 50, 20, 170));

		root.setBackground(new Background(new BackgroundFill(color, null, null)));
		root.setLeft(vaddtask);
		root.setBottom(haddtask);

		Scene scene = new Scene(root, 550, 350);
		scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
		stage.setTitle("Delete Task");
		stage.setScene(scene);
		stage.show();
		return stage;
	}

	// method to display an alert error
	public void displayAlert(String title, String content) {
		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setTitle(title);
		alert.setHeaderText(null);
		alert.setContentText(content);
		alert.showAndWait();
	}

	// method to display an alert information
	public void displayAlert1(String title, String content) {
		Alert success = new Alert(Alert.AlertType.INFORMATION);
		success.setTitle(title);
		success.setHeaderText(null);
		success.setContentText(content);
		success.showAndWait();
	}

}
