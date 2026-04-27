package application;

/*
 * The AddTask class displays a JavaFX window that allows the user to add new task data to the system (name, time, and value).
 *  The input is validated and added to the table view.
 * */

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class AddTask {

	Color color = Color.web("#CEE1F2");

	// method to display an page to add task details data
	// and validation the attribute
	public Stage addTask() {
		Stage stage = new Stage();

		BorderPane root = new BorderPane();
		root.setPadding(new Insets(20));

		Label ltaskname = new Label("Enter Task Name: \t\t  ");
		ltaskname.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
		ltaskname.setMinWidth(150);
		TextField ttaskname = new TextField();
		ttaskname.setPromptText("Task Name");
		HBox h1 = new HBox(10, ltaskname, ttaskname);
		h1.setAlignment(Pos.CENTER_LEFT);

		Label ltime = new Label("Enter Time Required:\t  ");
		ltime.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
		ltime.setMinWidth(150);
		TextField ttime = new TextField();
		ttime.setPromptText("Time");
		HBox h2 = new HBox(10, ltime, ttime);
		h2.setAlignment(Pos.CENTER_LEFT);

		Label lvalue = new Label("Enter Productivity Value:");
		lvalue.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
		lvalue.setMinWidth(150);
		TextField tvalue = new TextField();
		tvalue.setPromptText("Value");
		HBox h3 = new HBox(10, lvalue, tvalue);
		h3.setAlignment(Pos.CENTER_LEFT);

		VBox vaddtask = new VBox(15);
		vaddtask.getChildren().addAll(h1, h2, h3);
		vaddtask.setPadding(new Insets(10));

		Button add = new Button(" Add  ");
		Button cancel = new Button("Cancel");

		// Action to add task
		add.setOnAction(e -> {

			try {
				String name = ttaskname.getText().trim();
				float time;
				int value;

				String texttime = ttime.getText().trim();

				if (texttime.isEmpty()) {
					displayAlert("Input Error", "The Task Time field is empty !!!");
					return;
				}

				float timevalue;
				try {
					timevalue = Float.parseFloat(texttime);
				} catch (NumberFormatException ex) {
					displayAlert("Input Error", "The Task Time must be a number !!!");
					return;
				}

				if (timevalue % 1 != 0) {
					time = (float) (Math.floor(timevalue) + 0.5);
				} else {
					time = timevalue;
				}

				String textvalue = tvalue.getText().trim();
				if (textvalue.isEmpty()) {
					displayAlert("Input Error", "The Task Value field is empty !!!");
					return;
				}

				float valueint;

				try {
					valueint = Float.parseFloat(textvalue);
				} catch (NumberFormatException ex) {
					displayAlert("Input Error", "The Task Value must be a number !!!");
					return;
				}

				value = (int) Math.floor(valueint);

				if (name.isEmpty()) {
					displayAlert("Input Error", "The Task Name field is empty !!!");
					return;
				}

				Task newtask = new Task(name, time, value);
				HomeScene.tasklist.add(newtask);
				HomeScene.arrtask.add(newtask);
				HomeScene.tasktable.setItems(HomeScene.tasklist);
				stage.close();
				displayAlert1("Success", "The Task was added successfully");

			} catch (Exception ex) {
				displayAlert("Input Error", "Unexpected error occurred.");
			}
		});

		// Action to close the scene
		cancel.setOnAction(e -> {
			stage.close();
		});

		HBox haddtask = new HBox(10);
		haddtask.getChildren().addAll(add, cancel);
		haddtask.setPadding(new Insets(20, 50, 20, 170));

		root.setBackground(new Background(new BackgroundFill(color, null, null)));
		root.setLeft(vaddtask);
		root.setBottom(haddtask);

		Scene scene = new Scene(root, 550, 350);
		scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
		stage.setTitle("Add New Task");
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
