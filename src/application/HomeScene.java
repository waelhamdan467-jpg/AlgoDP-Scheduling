package application;
/*
 * The HomeScene class is responsible for the actions and interface methods displayed to the user.
 * method  viewHome(): Responsible for the basic division of the interface
 * method  Rightview(): Which defines the left side of the program
 * method  CenterView(): Which defines the Center side of the program
 * method  CenterDetails():The section containing the Table View, Algorithms Glass, and Text area for displaying the result
 * method  LeftDetailse():The section containing the file, add, delete, and edit task buttons, and a button to display dynamic tabs.
 * method  TaskTable():method that displays the table view
 * method  displayAlert(): Responsible for displaying the alert in the code
 * It contains the actions for all buttons in the program.
 * */

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class HomeScene extends BorderPane {
	static ObservableList<Task> tasklist;
	static TableView<Task> tasktable = new TableView<>();
	static ArrayList<Task> arrtask = new ArrayList<Task>(1);

	static TextArea arearesult = new TextArea();
	static TextField tentertime = new TextField();
	BorderPane border;
	Color color = Color.web("#CEE1F2");
	TextField tsearch;

	// constructor
	public HomeScene(AddTask addtask, UpdateTask updatetask, DeleteTask deletetask) {
		border = new BorderPane();
		tasklist = FXCollections.observableArrayList();
		addtask = new AddTask();
		updatetask = new UpdateTask();

		viewHome(addtask, updatetask, deletetask);
		setCenter(border);
	}

	// method to display all details in scene
	public void viewHome(AddTask objAddtask, UpdateTask objUpdatetask, DeleteTask objDeletetask) {

		BorderPane centerborder = new BorderPane();

		Label title = new Label("Scheduling System");
		title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
		title.setAlignment(Pos.CENTER);
		title.setPadding(new Insets(30, 0, -10, 35));

		centerborder.setTop(title);
		centerborder.setCenter(Rightview(objAddtask, objUpdatetask, objDeletetask));
		centerborder.setRight(CenterView());

		border.setCenter(centerborder);

	}

	// method to display a rectangular in left said scene
	// have an all button read, save, add ...etc
	private HBox Rightview(AddTask objAddtask, UpdateTask objUpdatetask, DeleteTask objDeletetask) {
		BorderPane rightb = new BorderPane();
		rightb.setCenter(LeftDetailse(objAddtask, objUpdatetask, objDeletetask));

		VBox vright = new VBox();
		vright.setPadding(new Insets(15));
		vright.setStyle(
				"-fx-background-color: #f7fafc; -fx-background-radius: 12; -fx-border-color: #e2e8f0; -fx-border-radius: 12;");
		vright.setPrefWidth(1200);
		vright.setPrefHeight(1000);
		vright.getChildren().add(rightb);

		DropShadow shadow = new DropShadow();
		shadow.setOffsetX(-3);
		shadow.setOffsetY(3);
		shadow.setColor(Color.color(0, 0, 0, 0.2));
		vright.setEffect(shadow);

		HBox hrightview = new HBox();
		hrightview.setPadding(new Insets(20));
		hrightview.setAlignment(Pos.TOP_LEFT);
		hrightview.getChildren().addAll(vright);

		return hrightview;
	}

	// method to display a square interface in center scene
	private HBox CenterView() {
		BorderPane centerb = new BorderPane();
		centerb.setCenter(CenterDetails());
		Label ll = new Label("\t\t\t\t\t\t\t\t");
		centerb.setRight(ll);

		VBox vcenter = new VBox();
		vcenter.setPadding(new Insets(15));
		vcenter.setStyle(
				"-fx-background-color: #f7fafc; -fx-background-radius: 12; -fx-border-color: #e2e8f0; -fx-border-radius: 12;");
		vcenter.setPrefWidth(1200);
		vcenter.getChildren().add(centerb);

		DropShadow shadow = new DropShadow();
		shadow.setOffsetX(-3);
		shadow.setOffsetY(3);
		shadow.setColor(Color.color(0, 0, 0, 0.2));
		vcenter.setEffect(shadow);

		HBox hCenterview = new HBox();
		hCenterview.setPadding(new Insets(20, 20, 20, 20));
		hCenterview.getChildren().add(vcenter);

		return hCenterview;
	}

	// method to display the details from center interface
	private VBox CenterDetails() {

		Label lentertime = new Label("Enter Total Time: ");
		lentertime.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		lentertime.setPadding(new Insets(5, 0, 0, 0));
		HBox hentertime = new HBox(10);
		hentertime.getChildren().addAll(lentertime, tentertime);
		hentertime.setPadding(new Insets(20));

		Label lsearch = new Label("Search by Task name: ");
		lsearch.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		lsearch.setPadding(new Insets(5, 0, 0, 0));
		tsearch = new TextField();
		SearchTask(tsearch);
		HBox hsearch = new HBox(10);
		hsearch.getChildren().addAll(lsearch, tsearch);
		hsearch.setPadding(new Insets(20));

		HBox htop = new HBox(50, hentertime, hsearch);

		Label lsolution = new Label("Show a Solution by: ");
		lsolution.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		lsolution.setPadding(new Insets(8, 0, 0, 0));
		Button bDynamicSolution = new Button("Dynamic Solution");
		bDynamicSolution.setPrefWidth(160);
		Button bGreedySolution = new Button("Greedy Solution");
		bGreedySolution.setPrefWidth(160);
		HBox hsolution = new HBox(15);
		hsolution.getChildren().addAll(lsolution, bDynamicSolution, bGreedySolution);
		hsolution.setPadding(new Insets(20));

		Label lresult = new Label("Result Calculation");
		lresult.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 18px;");
		lresult.setPadding(new Insets(10, 0, 0, 5));
		arearesult.setPrefSize(600, 200);
		arearesult.setWrapText(true);
		arearesult.setEditable(false);
		arearesult.setPadding(new Insets(8));
		VBox varea = new VBox(10);
		varea.getChildren().addAll(lresult, arearesult);
		varea.setPadding(new Insets(-20, 0, 0, 20));

		// Action to display Dynamic Solution
		bDynamicSolution.setOnAction(e -> {
			arearesult.clear();
			String timeText = tentertime.getText().trim();

			if (!timeText.matches("\\d+(\\.\\d)?")) {
				displayAlert("Input Error", "The time must contain only one decimal place.");
				return;
			}

			float timefloat = Float.parseFloat(timeText);
			int mult;
			if (timefloat % 1 == 0) {
				mult = 1;
			} else {
				mult = 2;
			}

			int timetotal = Math.round(timefloat * mult);

			long start = System.nanoTime();
			DynamicAlgorithm.DynamicMethodSolution(arearesult, arrtask, timetotal, mult);
			long finale = System.nanoTime();

			long time = finale - start;

			arearesult.appendText("\n-----------------------------------------\n");
			arearesult.appendText("Execution Time ( Dynamic ):\n");
			arearesult.appendText((time / 1000000) + " ms\n");
		});

		// Action to display Greedy Solution
		bGreedySolution.setOnAction(e -> {
			arearesult.clear();
			String timeText = tentertime.getText().trim();

			if (!timeText.matches("\\d+(\\.\\d)?")) {
				displayAlert("Input Error", "The time must contain only one decimal place.");
				return;
			}

			float timefloat = Float.parseFloat(timeText);

			int mult;

			if (timefloat % 1 == 0) {
				mult = 1;
			} else {
				mult = 2;
			}

			int timetotal = Math.round(timefloat * mult);

			long start = System.nanoTime();
			GreedyAlgorithm.GreedySolution(arearesult, arrtask, timetotal, mult);
			long finale = System.nanoTime();
			long time = finale - start;

			arearesult.appendText("\n-----------------------------------------\n");
			arearesult.appendText("Execution Time ( Greedy ):\n");
			arearesult.appendText((time / 1000000) + " ms\n");
		});

		VBox vcenter = new VBox(15);
		vcenter.getChildren().addAll(htop, hsolution, TaskTable(), varea);

		return vcenter;
	}

	// method to search an task name
	private void SearchTask(TextField tsearch) {

		tasktable.setItems(tasklist);

		tsearch.textProperty().addListener((observable, olde, newv) -> {
			String search = newv.trim().toLowerCase();
			if (search.isEmpty()) {
				tasktable.setItems(tasklist);
				return;
			}

			ObservableList<Task> filterlist = FXCollections.observableArrayList();
			for (Task task : tasklist) {
				if (task.getName().toLowerCase().contains(search)) {
					filterlist.add(task);
				}
			}
			tasktable.setItems(filterlist);
		});
	}

	// method to display the table view in the center said, return VBox have a table
	private VBox TaskTable() {

		tasktable.getColumns().clear();

		TableColumn<Task, String> nameCol = new TableColumn<>("Task");
		nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
		nameCol.setPrefWidth(300);

		TableColumn<Task, Integer> timeCol = new TableColumn<>("Time Required");
		timeCol.setCellValueFactory(new PropertyValueFactory<>("time"));
		timeCol.setPrefWidth(220);

		TableColumn<Task, Integer> valueCol = new TableColumn<>("Productivity Value");
		valueCol.setCellValueFactory(new PropertyValueFactory<>("value"));
		valueCol.setPrefWidth(220);

		tasktable.getColumns().addAll(nameCol, timeCol, valueCol);
		tasktable.setItems(tasklist);
		tasktable.setPrefSize(400, 300);

		VBox vtable = new VBox();
		vtable.setPadding(new Insets(20));
		vtable.getChildren().addAll(tasktable);

		return vtable;
	}

	// method to display the button in the lift said Refresh
	private BorderPane LeftDetailse(AddTask objAddtask, UpdateTask objUpdatetask, DeleteTask objDeletetask) {
		BorderPane leftborder = new BorderPane();

		Button ReadFile = new Button("Read File");
		ReadFile.setPrefWidth(150);
		Button SaveFile = new Button("Save File");
		SaveFile.setPrefWidth(150);
		Button AddTask = new Button("Add Task");
		AddTask.setPrefWidth(150);
		Button UpdateTask = new Button("Update Task");
		UpdateTask.setPrefWidth(150);
		Button deleteTask = new Button("Delete Task");
		deleteTask.setPrefWidth(150);
		Button refresh = new Button("Refresh Table");
		refresh.setPrefWidth(150);
		Button displayDynamic = new Button("Dynamic Table");
		displayDynamic.setPrefWidth(150);
		Button Logout = new Button("Log out");
		Logout.setPrefWidth(150);

		// Action to read data from a file
		ReadFile.setOnAction(e -> {
			Stage stage = new Stage();
			FileManagment.Readfiled(stage);

		});

		// Action to save task to file
		SaveFile.setOnAction(e -> {

			Stage stage = new Stage();
			FileManagment.WriteFile(stage);
		});

		// Action to add a new task
		AddTask.setOnAction(e -> {
			objAddtask.addTask();

		});

		// Action to Update task
		UpdateTask.setOnAction(e -> {
			Task taskupd = tasktable.getSelectionModel().getSelectedItem();
			if (taskupd == null) {
				displayAlert("Selection Error", "Please select an Task to Update it !!!");
				return;
			}
			objUpdatetask.UpdateTask(taskupd);

		});

		// Action to delete task
		deleteTask.setOnAction(e -> {
			Task taskdel = tasktable.getSelectionModel().getSelectedItem();
			if (taskdel == null) {
				displayAlert("Selection Error", "Please select an Task to Delete it !!!");
				return;
			}
			objDeletetask.DeleteTask(taskdel);

		});

		// Action to Display a Dynamic Table
		displayDynamic.setOnAction(e -> {
			if (DynamicAlgorithm.arraydp == null) {
				displayAlert("Error", "First, the Dynamic Algorithm must be Run.");
				return;
			}

			Stage stage = new Stage();

			BorderPane root = new BorderPane();
			root.setCenter(DynamicAlgorithm.PrintTheTable());

			Scene scene = new Scene(root, 800, 550);
			stage.setScene(scene);
			stage.setTitle("Dynamic Table");
			stage.initModality(Modality.APPLICATION_MODAL);
			stage.show();

		});

		// Action to refresh the data in the Table
		refresh.setOnAction(e -> {
			tsearch.clear();
			tasktable.setItems(tasklist);
		});

		// Action to close the system
		Logout.setOnAction(e -> {
			Stage soso = (Stage) Logout.getScene().getWindow();
			soso.close();
		});

		VBox vliftButtontop = new VBox(20);
		vliftButtontop.setPadding(new Insets(40, 0, 0, 35));
		vliftButtontop.getChildren().addAll(ReadFile, SaveFile, AddTask, UpdateTask, deleteTask, displayDynamic,
				refresh);

		VBox vliftButtonB = new VBox(15);
		vliftButtonB.setPadding(new Insets(300, 0, 0, 35));
		vliftButtonB.getChildren().addAll(Logout);

		leftborder.setTop(vliftButtontop);
		leftborder.setBottom(vliftButtonB);

		return leftborder;
	}

	// method to display an alert error
	public void displayAlert(String title, String content) {
		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setTitle(title);
		alert.setHeaderText(null);
		alert.setContentText(content);
		alert.showAndWait();
	}

}
