---

**Feedback erhalten von:**

`Andreas Schaffhauser`

## Ihre Reflexion

```
Für mich war hilfreich zu wissen ein booleanische methode zu erstellen um einfach eine Variable zu testen, z.B. ob sie in eine bestimmte bereich ist (zwischen 5 und 50).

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

import java.util.ArrayList;

Anstatt immer:
index >= 0 && index <= myArrayList.size()
zu schreiben kann man eine methode isValidIndew schreiben.

private boolean isValidIndex(index) {
    boolean isValidIndex = false ;
    if(index >=0 && index <= myArrayListe.size()){
	isValidIndex = true;
	return isValidIndex;
    return isValidIndex;
    }
}

und danach 

if(isValidIndex){...}

benutzen.

Ich habe auch den Pseudo-UML besser kennen gelernt. Durch die - oder + vor die Instanzvariablen und die Methoden um zu wissen ob als sie private oder public gezeichnet sind.
```
