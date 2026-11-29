package personnages;

public class Ronin extends Humain {

	
	private int honneur = 1;
	public Ronin(String nom, String boisson, int argent) {
		super(nom, boisson, argent);
	}

	public void donner(Commercant beneficiare) {
		int argentDonne = argent/10;
		parler(beneficiare.getNom() + " prend ces " + argentDonne + " sous.");
		beneficiare.recevoir(argentDonne);
		argent -= argentDonne;
	}
	
	public void provoquer(Yakuza adversaire) {
		parler("Je t'ai retrouvé vermine, tu vas payer pour ce que tu as fait à ce pauvre marchand!");
		int force = honneur * 2;
		int forceAdv = adversaire.getReputation();
		if (force >= forceAdv) {
			parler("Je t'ai eu petit yakuza!");
			int gain = adversaire.perdre();
			argent += gain;
			honneur += 1;
		} else {
			parler("J'ai perdu contre ce yakuza, ma bourse et mon honneur vont en prendre un coup.");
			adversaire.gagner(argent);
			argent = 0;
			honneur -= 1;
		}
	}
	
}
