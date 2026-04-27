package application;

/*
 * The Main class is the class responsible for starting the program and displaying the screen containing the buttons.
 * */
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;

public class Main extends Application {

	private HomeScene home;
	private AddTask addtask;
	private UpdateTask updatetask;
	private DeleteTask deletetask;

	Color color = Color.web("#7BADDB");

	@Override
	public void start(Stage primaryStage) {
		addtask = new AddTask();
		updatetask = new UpdateTask();
		deletetask = new DeleteTask();

		home = new HomeScene(addtask, updatetask, deletetask);

		BorderPane root = new BorderPane();
		root.setCenter(home);
		root.setBackground(new Background(new BackgroundFill(color, null, null)));

		Scene scene = new Scene(root, 400, 400);
		scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
		primaryStage.setMaximized(true);
		primaryStage.setTitle("Scheduling System");
		primaryStage.setScene(scene);
		primaryStage.show();

	}

	public static void main(String[] args) {
		launch(args);
	}
}
