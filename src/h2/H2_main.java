package h2;

import java.util.Arrays;

public class H2_main {
	
	public static int[] change(int[] a, int[] b, int start, int end) {
		
		if (end <= start) {
			return new int[0];
		}
		
		boolean identical = Arrays.compare(a,  b) == 0;
		
		if (!identical) {
			return Arrays.copyOfRange(a,  0,  a.length);
		}
		
		// identical == true
		Arrays.sort(a);
		return Arrays.copyOfRange(a, start, end);
	}

	public static void main(String[] args) {
		// zum testen
		System.out.println(Arrays.toString(
				change(new int[]{2, 7, 1, 9}, new int[]{2, 7, 1, 9}, 3, 2)
				));

	}

}
