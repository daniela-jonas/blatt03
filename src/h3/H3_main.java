package h3;

public class H3_main {

	public static void main(String[] args) {
		int max = 500; 							//wie viele Personen maximal einen Fixplatz erhalten dürfen
		int fix = 400; 							//wie viele Personen bereits einen Fixplatz für die Veranstaltung erhalten haben
		int wartend = 250; 						//wie viele Personen sich noch auf der Warteliste für einen Fixplatz befinden
		boolean istVoll = false; 				//true - keine Fixplätze vergeben werden, ansonsten false
		
		if(max - fix == 0) {
			istVoll = true;
		}
		else {
			istVoll = false;
		}
		System.out.println("Full:" + istVoll);
		System.out.println("Waiting:" + wartend);
		System.out.println("Fix:" + fix);
		
		if(fix < max && wartend > 0) {
			int freiPlatz = max - fix;
			
			if(wartend <= freiPlatz) {
				fix = fix + wartend;
				wartend = 0;
			}
			else {
				fix = max;
				wartend = wartend - freiPlatz;
			}
			
		}
		
		if(fix == max) {
			istVoll = true;
		}
		
		System.out.println("Full:" + istVoll);
		System.out.println("Waiting:" + wartend);
		System.out.println("Fix:" + fix);
	}
}


