public class ForLoopDemo {
	public static void main(String[] args) {
		String[] woerter = new String[5];
		
		woerter[0] = "eins";
		woerter[1] = "zwei";
		woerter[2] = "drei";
		woerter[3] = "vier";
		woerter[4] = "fünf";
		
		for(int i = 4; i >= 0; i--) {
			System.out.println(woerter[i]);
		}
		
		int cnt = 0;
		while (cnt <= 4) {
			System.out.println(woerter[cnt]);
			cnt ++;
		}
		
	}
	
}