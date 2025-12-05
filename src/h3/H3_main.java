package h3;

public class H3_main {

	public static void main(String[] args) {
		Mensch m = new Mensch();
		m.setName("Allie");
		m.setGebJahr(2005);
		m.setAlter();
		System.out.println(m.getName() + " " + m.getGebJahr() + " " + m.getAlter());

	}

}
