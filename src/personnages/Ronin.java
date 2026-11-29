package personnages;

public class Ronin extends Humain {

	
	int honneur = 1;
	public Ronin(String nom, String boisson, int argent) {
		super(nom, boisson, argent);
	}

	public void donner(Commercant beneficiare) {
		int argentDonne = argent/10;
		parler(beneficiare.getNom() + " prend ces " + argentDonne + " sous.");
		beneficiare.recevoir(argentDonne);
		argent -= argentDonne;
	}
	
}
