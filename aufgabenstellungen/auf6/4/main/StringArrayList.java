package main;
public class StringArrayList {
	java.util.ArrayList<String> myArrayList = new java.util.ArrayList<String>();
	
	public int add(String value) {
		if(value == null) {
			return -1;
		}
		myArrayList.add(value);
		return myArrayList.indexOf(value);
	}
	
	public String get(int index) {
		return myArrayList.get(index);
	}
	
	public void set(int index, String value) {
		if (index >= 0 && index <= myArrayList.size()) {
			// Check if arraylist is empty
			if (myArrayList.isEmpty() == true) {
				System.out.println("This Array is emtpy");
				return;
			}
			if (myArrayList.get(index) instanceof String && value != null) {
				myArrayList.set(index, value);
			}
		}
	}
	
	public void remove(int index) {
		if (index >= 0 && index <= myArrayList.size()) {
			myArrayList.remove(index);
		}
	}
	
	public int size() {
		return myArrayList.size();
	}
	
	public int indexOf(String value) {
		return myArrayList.indexOf(value);
	}
	
	public void clear() {
		myArrayList.clear();
		return;
	}
	
	public boolean isEmpty() {
		return myArrayList.isEmpty();
	}
	
	public String[] toArray() {
		return myArrayList.toArray(new String[0]);
	}
}
