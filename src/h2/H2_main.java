package h2;

public class H2_main {

	public static void main(String[] args) {
		int jahr = 2025;
		boolean schalt = true;
		
		if(jahr % 4 == 0) {
			schalt = true;
		}
		else {
			schalt = false;
		}
		
		System.out.println(jahr);
		System.out.println(schalt);

	}

}
