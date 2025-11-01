package h1;

public class H1_main {

	public static void main(String[] args) {
		double guthaben = 0, monEingang = -200;
		int rating = -2;
		boolean warnhinweis = false, negativ = true;
		
			
		if(guthaben < 0) {
			negativ = true;
			
			if(monEingang < guthaben) {
				if(rating < 0) {
					warnhinweis = true;
				}
			}
			else {
				warnhinweis = false;
			}

			if(monEingang >= guthaben) {
				rating = rating + 1;
			}
			else {
				rating = rating - 1;
			}
			
			
			}
		else {
			negativ = false;
		}
		
		if(guthaben > 0) {
			rating = rating + 3;
		}
		
		if(guthaben == 0) {
			rating = rating + 2;
		}
		
		System.out.println("Negativ: " + negativ + ", rating: " + rating + ", warninweis: " + warnhinweis);

	}

}
