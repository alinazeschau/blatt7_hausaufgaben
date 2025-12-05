package h1;

public class Zahl {
	public boolean even, small, positive;
	public int num;
	
	public void setEven() {
		// gerade, wenn der Betrag von num durch 2 teilbar ist
		even = Math.abs(num) % 2 == 0;
	}
	
	public void setSmall() {
		// small genau dann true, wenn num < 100
		small = num < 100;
	}
	
	public void setPositive() {
		// positive genau dann true, wenn num > 0
		positive = num > 0;
	}

}
