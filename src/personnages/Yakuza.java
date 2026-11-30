package personnages;

public class Yakuza  extends Humain {

	private int reputation = 0;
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
		parler("J'ai piqué les " + argentGain + " sous de " + nomMarchand + ", ce qui me fait " + 
		argent + " sous dans ma poche. Hi ! Hi ! ");
		reputation += 1;
	}

	protected int getReputation() {
		return reputation;
	}
	
	protected int perdre() {
		int perte = argent;
		parler("J'ai perdu mon duel et mes " + argent + " sous, snif... J'ai déshonoré le clan de " + clan);
		argent = 0;
		if (reputation > 0) {
			reputation -= 1;
		}
		return perte;
	}
	
	protected void gagner(int gain) {
		parler("Ce ronin pensait vraiment battre " + getNom() + " du clan de " + clan + 
				" ? J'ai dépouillé de ses " + gain + " sous.");
		argent += gain;
		reputation += 1;
	}
	
	@Override
	public void direBonjour() {
		super.direBonjour();
		parler("Mon clan est celui de " + clan);
	}
}
