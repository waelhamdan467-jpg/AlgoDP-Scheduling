package application;

/*
 * This class contains the implementation of Array List with all the methods we need in this project
 * add(T) ; delete(T) ; delete(index) ; get() ;size() ; isEmpty() ; Clear()
 * and a set of private method helpers checkCapacity() ; elementIndex(T) ;checkIndex(index)
 * */

public class ArrayList<T> {

	private T[] arr;
	private int size;

	// Constructor
	public ArrayList(int capacity) {
		if (capacity <= 0) {
			capacity = 5;
		}

		arr = (T[]) new Object[capacity];
		size = 0;
	}

	// method to increase the array capacity when it is full
	private void checkCapacity() {
		if (size >= arr.length) {
			T[] arrt = (T[]) new Object[arr.length * 2];

			for (int i = 0; i < arr.length; i++) {
				arrt[i] = arr[i];
			}
			arr = arrt;

		}
	}

	// method to add data to the array list
	public void add(T data) {
		checkCapacity();
		arr[size] = data;
		size++;
	}

	// method to remove the value of element
	public boolean delete(T data) {
		int index = elementIndex(data);
		if (index != -1) {
			delete(index);
			return true;
		}
		return false;
	}

	/*
	 * method to remove element by index, return target element
	 */
	public T delete(int index) {
		checkIndex(index);
		T target = arr[index];

		// shift lift
		for (int i = index; i < size - 1; i++) {
			arr[i] = arr[i + 1];
		}

		// to clear the last element after shift
		arr[size - 1] = null;
		size--;

		return target;

	}

	// method to return the element about index
	public T get(int index) {
		checkIndex(index);
		return arr[index];
	}

	// method to find index of element
	private int elementIndex(T data) {
		if (data == null) {
			for (int i = 0; i < size; i++) {
				if (arr[i] == null) {
					return i;
				}
			}
		} else {
			for (int i = 0; i < size; i++) {
				if (arr[i] != null && arr[i].equals(data)) {
					return i;
				}
			}
		}
		return -1;
	}

	// method to check a valid index
	private void checkIndex(int index) {
		if (index < 0 || index >= size)
			throw new IndexOutOfBoundsException("Exception, The Index " + index + " out of bound");
	}

	// method to clear a data from the list
	public void clear() {
		for (int i = 0; i < size; i++) {
			arr[i] = null;
		}
		size = 0;
	}

	// method to return a number of element in array
	public int size() {
		return size;
	}

	// method to check if array is empty
	public boolean isEmpty() {
		return size == 0;
	}

}
