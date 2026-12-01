public class StringArrayTestDrive {
	public static void main (String[] args){
		StringArray wrapper = new StringArray();
		
		wrapper.set(0, "A");
		test("A", wrapper.get(0));
		
		wrapper.set(1, null);
		test("A", wrapper.get(1));
		
		wrapper.set(0, "C");
		test("A", wrapper.get(0));
		
		wrapper.set(0, "A");
		System.out.println(wrapper.size());
	
		wrapper.set(0, "B");
		System.out.println(wrapper.size());
		
		// Überschreiben
		StringArray wrapper2 = new StringArray();
		
		wrapper2.set(0, "A");
		wrapper2.remove(0);

		test("A", wrapper2.get(0));
		System.out.println("Ende " + wrapper2.size());
		
		
		//1.2 Test
		StringArray songList = new StringArray();
		songList.add("WonderWall");
		songList.add("Je ne parle pas Français");
		songList.add("Gib mir Sonne");
		songList.add("Down to the waterline");
		songList.add("Aline");
		songList.add("Beat it");
		songList.add("Dance Monkey");
		songList.add("Money, Money, Money");
		songList.add("All I Want for Christmas is You");
		songList.add("J'ai encore rêvé d'elle");
		

		
		System.out.println(songList.size());
		songList.add("Der Kommissar");
		System.out.println(songList.size());
		test("Der Kommissar", songList.get(10));
		
		for (int i = 0; i < songList.size(); i++) {
			System.out.print(songList.get(i) + ", ");
		}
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
