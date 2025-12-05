package h1;

public class H1_main {

	public static void main(String[] args) {
		
		Zahl z = new Zahl();
		
		// Beispielhafte Tests 8beliebig aenderbar)
		z.num = 40;
		z.setEven();
		z.setSmall();
		z.setPositive();
		System.out.println("num=" + z.num + "  even=" + z.even + "  small=" + z.small + "  positive=" + z.positive);

	}

}
 