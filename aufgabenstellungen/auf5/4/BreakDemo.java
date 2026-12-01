public class BreakDemo {
	public static void main (String[] args) {
		BreakDemo demo = new BreakDemo();
		
		int[] array1 = {10, 20, 30, 40, 50, 60, 70};
		int[] array2 = {5, 15, 25, 35, 45};
		int[] array3 = {60, 70, 80, 90};
		int[] array4 = {};
		
		//demo.search(60, array1);
		System.out.println(demo.findFirstIndex(array1, 50));
	}
	
	public void search(int krit, int[] array) {
		int i = 0;
		System.out.println("Überprüfte Werte:");
		while (true) {
			if (array.length == 0) {
				System.out.println("Array leer. Wert nicht gefunden.");
				break;
			}
			
			if (array[i] == krit) {
				System.out.println("Gefundener Wert: " + array[i]);
				break;
			} else {
				System.out.println(array[i]);
				i++;
				if (i >= array.length) {
					System.out.println("Wert nicht gefunden.");
					break;
				}
			}
		}
	}
	
	public int findFirstIndex(int[] numbers, int limit) {
		int i = 0;
		boolean found = false;
		while ((i < numbers.length) && (found == false)) {
			
			//System.out.println("Index: " + i + ", Zahl: " + numbers[i]);
			
			if (numbers[i] > limit) {
				found = true;
				//System.out.println("Der Index des gefundenen Wertes ist " + i);
				return i;
			}
			i++;
		}
		return -1;
	}
}

/*
	4.2.1: Die Zahl 70 wird nicht überprüft, da das Kriterium davor schon gefunden wurde.
*/

