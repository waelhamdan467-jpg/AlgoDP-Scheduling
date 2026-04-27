package application;

/*
 * This class validates all input field name, time, value 
 * if entered incorrect data, display an error alert, and IllegalArgumentException
*/

public class Task implements Comparable<Task> {

	private String name;
	private float time;
	private float value;

	public Task(String name, float time, float value) {
		setName(name);
		setTime(time);
		setValue(value);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		if (name == null || name.trim().isEmpty()) {
			throw new IllegalArgumentException("Name cannot be empty");
		} else {
			this.name = name;
		}
	}

	public float getTime() {
		return time;
	}

	public void setTime(float time) {
		if (time <= 0) {
			throw new IllegalArgumentException("Time cannot be negative or Zero");
		}
		this.time = time;
	}

	public float getValue() {
		return value;
	}

	public void setValue(float value) {
		if (value <= 0) {
			throw new IllegalArgumentException("Value cannot be negative or Zero");
		}
		this.value = value;
	}

	@Override
	public String toString() {
		return name + "," + time + "," + value;
	}

	@Override
	public int compareTo(Task o) {
		return this.name.compareTo(o.name);
	}

}
