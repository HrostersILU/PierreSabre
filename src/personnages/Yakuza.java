package personnages;

import personnages.Commercant;

public class Yakuza  extends Humain {

	int reputation = 0;
	String clan;
	public Yakuza(String nom, String boisson, int argent, String clan) {
		super(nom, boisson, argent);
		this.clan = clan;
	}

	public void extorquer (Commercant victime) {
		parler("Tiens, tiens, ne serait-ce pas un faible marchand qui passe par là?");
		String nomMarchand = victime.getNom();
		parler(nomMarchand + ", si tu tiens à la vie, donne moi ta bourse!");
		int argentGain = victime.seFaireExtorquer();
		argent += argentGain;
		parler("J'ai piqué les " + argentGain + " sous de " + nomMarchand + ", ce qui me fait " + argent + " sous dans ma poche. Hi ! Hi ! ");
		reputation += 1;
	}
	
	
}
