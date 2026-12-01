public class StringArray {
	String[] myArray = new String[10];
	
	String get(int index) {
		if (index < 0 || index > myArray.length || myArray[index] == null) {
			return null;
		} else {
		return myArray[index];
		}
	}
	
	void set(int index, String value) {
		if (index >= 0 && index <= myArray.length && value != null) {
			myArray[index] = value;
		}
	} 
	
	int size() {
		int counter = 0;
		for (int i = 0; i < myArray.length; i++) {
			if (myArray[i] != null) {
				counter++;
			}
		}
		return counter;
	}
	
	void remove(int index) {
		if (index >= 0 && index <= myArray.length) {
			myArray[index] = null;
		}
	}
	
	// 1.2 Resize Logik
	// Leerer Array
	int add(String value) {
		if (value == null) { return -1; }
		
		// Wenn Array voll ist
		if (size() == myArray.length) {
			String[] copyArray = new String[myArray.length + myArray.length / 2];
			
			for (int i = 0; i < myArray.length; i++) {
				copyArray[i] = myArray[i];
			}
			// Referenz des größeren copyArrays wird in myArray gespeichert. 
			myArray = copyArray;

		} 
		// Wenn Array nicht voll ist dann jeden Index auf null prüfen
		for (int i = 0; i < myArray.length; i++) {
			if (myArray[i] == null) {
				set(i, value);
				return i;
			}
		}
		return 0;
	}
}