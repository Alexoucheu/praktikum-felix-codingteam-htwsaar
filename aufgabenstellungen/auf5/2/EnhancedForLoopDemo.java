public class EnhancedForLoopDemo {
	public static void main (String[] args) {
		String[] woerter = new String[5];
		
		woerter[0] = "eins";
		woerter[1] = "zwei";
		woerter[2] = "drei";
		woerter[3] = "vier";
		woerter[4] = "fünf";
		
		for (String wort : woerter) {
			System.out.println(wort);
		}
		
	}
}