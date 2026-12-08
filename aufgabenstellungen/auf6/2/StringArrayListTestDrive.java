 public class StringArrayListTestDrive {
	public static void main(String[] args) {
		StringArrayList wrapper = new StringArrayList();
		
		wrapper.add("A");
		test("A", wrapper.get(0));
		
		wrapper.add("Z");
		test("A", wrapper.get(1));
		
		wrapper.set(0, "C");
		test("A", wrapper.get(0));
		
		wrapper.set(0, "A");
		System.out.println("Size: " + wrapper.size());
	
		wrapper.set(0, "B");
		System.out.println("Size: " + wrapper.size());
		
		for (int i = 0; i < wrapper.size(); i++) {
			System.out.print(wrapper.get(i));
		} System.out.println("");

		// Zwei Abläufe besonders überprüfen
		StringArrayList besonders = new StringArrayList();
		System.out.println(besonders.size());
		besonders.set(0, "A");
		System.out.println("Der Array hat die Größe " + besonders.size());
		
		besonders.add("A");
		besonders.add("B");
		besonders.add("C");
		besonders.remove(1);
		System.out.println(besonders.add("D"));
		test("D", besonders.get(2));
		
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