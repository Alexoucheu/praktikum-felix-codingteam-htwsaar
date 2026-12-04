import java.util.ArrayList;

public class StringArrayList {
	ArrayList<String> myArrayList = new ArrayList<String>();
	
	int add(String value) {
		if(value == null) {
			return -1;
		}
		myArrayList.add(value);
		return myArrayList.indexOf(value);
	}
	
	String get(int index) {
		return myArrayList.get(index);
	}
	
	void set(int index, String value) {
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
	
	void remove(int index) {
		if (index >= 0 && index <= myArrayList.size()) {
			myArrayList.remove(index);
		}
	}
	
	int size() {
		return myArrayList.size();
	}
	
}
