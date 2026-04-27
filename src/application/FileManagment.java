package application;

/*The File Management class is responsible for reading and saving files.
 *A file is read by specifying a format by the user, and these values ​​are then assigned to a Table view. 
 *When a task is added, modified, or deleted, if the user wants to save. 
 *the file to which the save will be made is automatically selected.
 **/

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class FileManagment {

	// method to read the file and insert to table view
	public static void Readfiled(Stage primaryStage) {
		FileChooser fileChooser = new FileChooser();
		fileChooser.setTitle("Open Task File (Task Data)");
		fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
		File file = fileChooser.showOpenDialog(primaryStage);
		HomeScene.arearesult.clear();

		if (file != null) {
			try (Scanner input = new Scanner(file)) {

				int numtask = 0;
				float totaltime = 0;
				if (input.hasNextLine()) {
					String lineOne = input.nextLine().trim();
					numtask = Integer.parseInt(lineOne);
				}
				if (input.hasNextLine()) {
					String lineTwo = input.nextLine().trim();
					totaltime = Float.parseFloat(lineTwo);
				}

				int mult;
				if (totaltime % 1 == 0) {
					mult = 1;
				} else {
					mult = 2;
				}

				HomeScene.arrtask = new ArrayList<>(numtask);
				HomeScene.tasklist.clear();
				while (input.hasNextLine()) {
					String line = input.nextLine().trim();
					if (line.isEmpty()) {
						continue;
					}

					String[] data = line.split(",");
					if (data.length == 3) {
						String taskname = data[0].trim();
						float time = Float.parseFloat(data[1].trim());
						float vv = Float.parseFloat(data[2].trim());
					

						Task task = new Task(taskname, time, vv);
						HomeScene.arrtask.add(task);
						HomeScene.tasklist.add(task);
					}
				}

				HomeScene.tasktable.setItems(HomeScene.tasklist);
				HomeScene.tasktable.refresh();

				int time = Math.round(totaltime * mult);

				HomeScene.tentertime.setText(String.valueOf(totaltime));
				DynamicAlgorithm.DynamicMethodSolution(HomeScene.arearesult, HomeScene.arrtask, time, mult);
				HomeScene.arearesult.appendText("\n****************************************************\n");
				GreedyAlgorithm.GreedySolution(HomeScene.arearesult, HomeScene.arrtask, time, mult);

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	// method to Write a Task Data in the file
	public static void WriteFile(Stage primaryStage) {
		FileChooser fileChooser = new FileChooser();
		fileChooser.setTitle("Save Task to File");
		fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
		File file = fileChooser.showSaveDialog(primaryStage);

		if (file != null) {
			try (FileWriter write = new FileWriter(file)) {

				int numb = HomeScene.arrtask.size();
				String ttime = HomeScene.tentertime.getText().trim();

				float timevalue;
				if (ttime.isEmpty()) {
					timevalue = 5.0f;
				} else {
					float timevaluetext = Float.parseFloat(ttime);

					if (timevaluetext % 1 != 0) {
						timevalue = (float) (Math.floor(timevaluetext) + 0.5);
					} else {
						timevalue = timevaluetext;
					}
				}

				write.write(numb + "\n");
				write.write(timevalue + "\n");

				for (int i = 0; i < HomeScene.arrtask.size(); i++) {
					Task t = HomeScene.arrtask.get(i);
					write.write(t.getName() + "," + t.getTime() + "," + t.getValue());
					if (i < HomeScene.arrtask.size() - 1) {
						write.write("\n");
					}
				}

				displayAlert1("Success", "Data saved to file successfully.");

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	// method to display an alert information
	public static void displayAlert1(String title, String content) {
		Alert success = new Alert(Alert.AlertType.INFORMATION);
		success.setTitle(title);
		success.setHeaderText(null);
		success.setContentText(content);
		success.showAndWait();
	}

}
