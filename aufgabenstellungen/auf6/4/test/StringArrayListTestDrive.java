package test;
import main.StringArrayList;
 public class StringArrayListTestDrive {
	public static void main(String[] args) {
		StringArrayList wrapper = new StringArrayList();
		
		// indexOf liefert den Index des ersten Treffers. Wenn es keinen Treffer gibt, gibt die Methode -1 zurück.
		
		wrapper.add("Lesen");
		wrapper.add("Testen");
		wrapper.add("Lesen");
		System.out.println(wrapper.indexOf("Lesen"));
		System.out.println(wrapper.indexOf("Abgeben"));
		/* 
		Erwartete Rückgabewerte
				indexOf("Lesen") --> 0
				indexOf("Abgeben") --> -1
		*/
		
		wrapper.remove(0);
		System.out.println(wrapper.indexOf("Lesen"));
		// indexOf("Lesen") --> 1
		
		StringArrayList testArrayList = new StringArrayList();
		
		System.out.println(testArrayList.isEmpty());
		testArrayList.add("Lesen");
		testArrayList.add("Testen");
		System.out.println(testArrayList.isEmpty());
		
		System.out.println(testArrayList.toArray());
		
		testArrayList.clear();
		System.out.println(testArrayList.size());
		System.out.println(testArrayList.isEmpty());
		System.out.println(testArrayList.add("Abgeben"));
		
		
	}
	
	private static void test(String expected, String actual) {
		String result = "Expected: " + expected + " - Actual: " + actual;
		if (expected.equals(actual)) {
			System.out.println("OK " + result);
		} else {
			System.out.println("<> " + result);
		}
	}
}