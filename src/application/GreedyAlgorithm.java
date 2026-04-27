package application;

/*
 * The class containing the Greedy Solution algorithm's method examines the list of tasks in order and selects each task
 * ensuring that the total remaining time is not exceeded. 
 * The result is then printed. 
 * */
import javafx.scene.control.TextArea;

public class GreedyAlgorithm {

	public static void GreedySolution(TextArea output, ArrayList<Task> arrtask, float totaltime, int mult) {

		output.appendText("Greedy Result Calculation\n");

		int timetotalcalculate = 0;
		int sumvalue = 0;

		for (int i = 0; i < arrtask.size(); i++) {
			Task t = arrtask.get(i);
			int timetask = Math.round(t.getTime() * mult);

			if (timetotalcalculate + timetask <= totaltime) {
				output.appendText(t.getName() + " (Time=" + t.getTime() + ", Productivity=" + t.getValue() + ")\n");
				timetotalcalculate += timetask;
				sumvalue += t.getValue();
			}
		}

		output.appendText("\n ==> Total Productivity = " + sumvalue + "\n");
		output.appendText(" ==> Total Time Used = " + (timetotalcalculate / (float) mult) + " hours\n");
	}
}
