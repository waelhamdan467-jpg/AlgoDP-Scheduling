package application;

/*
 * This class, which contains the Dynamic Method Solution algorithm, 
 * calculates the optimal solution set of tasks that yields the highest value based on the input time (calculating maximum possible output).
 * It also includes the PrintTheTable():
 * which prints the necessary details for tracking the algorithm's operation allowing us to understand how it works.
 * */

import java.util.Locale;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class DynamicAlgorithm {
	static TextArea areatable = new TextArea();
	static float[][] arraydp;
	static int[] timetask;
	static float[] valuetask;
	static int nsize;
	static int stotaltime;

	// method to solve to problem in project (Dynamic solution)
	public static void DynamicMethodSolution(TextArea output, ArrayList<Task> arrtask, int totaltime, int mult) {

		int n = arrtask.size();

		float[][] dp = new float[n + 1][totaltime + 1];
		arraydp = dp;
		nsize = n;
		stotaltime = totaltime;

		for (int i = 1; i <= n; i++) {
			int time = Math.round(arrtask.get(i - 1).getTime() * mult);
			int prod = (int) arrtask.get(i - 1).getValue();

			for (int j = 0; j <= totaltime; j++) {
				if (time > j) {
					dp[i][j] = dp[i - 1][j];
				} else {
					dp[i][j] = Math.max(dp[i - 1][j], prod + dp[i - 1][j - time]);
				}
			}
		}

		timetask = new int[n + 1];
		valuetask = new float[n + 1];

		for (int i = 1; i <= n; i++) {
			timetask[i] = Math.round(arrtask.get(i - 1).getTime() * mult);
			valuetask[i] = arrtask.get(i - 1).getValue();
		}

		PrintTheTable();
		output.appendText("Dynamic Result Calculation\n");

		int timeremaining = totaltime;
		float sumvalue = dp[n][totaltime];
		float timetotal = 0;

		for (int i = n; i > 0; i--) {
			if (dp[i][timeremaining] != dp[i - 1][timeremaining]) {

				Task t = arrtask.get(i - 1);
				float timetask = t.getTime();

				output.appendText(t.getName() + " (Time=" + timetask + ", Productivity=" + t.getValue() + ")\n");

				timeremaining -= Math.round(t.getTime() * mult);
				timetotal += Math.round(t.getTime() * mult);
			}
		}

		output.setScrollTop(Double.MAX_VALUE);
		output.appendText("\n ==> Total Productivity = " + sumvalue  + "\n");
		output.appendText(" ==> Total Time Used = " + (timetotal / mult) + " hours\n");
	}

	// method to print the Dynamic table (all details table)
	// and by tracking how the algorithm works
	public static VBox PrintTheTable() {
		VBox vtable = new VBox(10);
		Label ltitel = new Label("Dynamic Programming Table");
		ltitel.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");
		areatable.setMaxSize(1000, 1000);
		areatable.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
		areatable.setEditable(false);
		areatable.clear();

		// print time foe each task
		areatable.appendText(String.format(Locale.ENGLISH, "%-10s", "Times: "));
		for (int i = 1; i <= nsize; i++) {
			areatable.appendText(String.format(Locale.ENGLISH, "%-6d", timetask[i]));
		}
		areatable.appendText("\n");

		// print value for each task
		areatable.appendText(String.format(Locale.ENGLISH, "%-10s", "Values: "));
		for (int i = 1; i <= nsize; i++) {
			areatable.appendText(String.format(Locale.ENGLISH, "%6.2f", valuetask[i]));
		}
		areatable.appendText("\n\n");

		areatable.appendText(String.format(Locale.ENGLISH, "%-6s", "i/cap"));
		for (int cap = 0; cap <= stotaltime; cap++) {
			areatable.appendText(String.format(Locale.ENGLISH, "%-6d", cap));
		}
		areatable.appendText("\n");
		areatable.appendText("-------------------------------------------------------------------------------------\n");

		for (int i = 0; i <= nsize; i++) {
			areatable.appendText(String.format(Locale.ENGLISH, "%-6s", "i=" + i));
			for (int cap = 0; cap <= stotaltime; cap++) {
				areatable.appendText(String.format(Locale.ENGLISH, "%6.2f", arraydp[i][cap]));
			}
			areatable.appendText("\n");
		}

		vtable.getChildren().addAll(ltitel, areatable);
		vtable.setPadding(new Insets(20));
		VBox.setVgrow(areatable, Priority.ALWAYS);
		return vtable;
	}

}
