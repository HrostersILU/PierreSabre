package personnages;

import java.util.Random;

public class Traitre extends Samourai{

	private int traitrise = 0;
	private Random random = new Random();
	public Traitre(String nom, String boisson, int argent, String seigneur) {
		super(nom, boisson, argent, seigneur);
	}
	
	@Override
	public void direBonjour() {
		super.direBonjour();
		parler("Mais mon niveau de traîtrise est : " + traitrise + ". Chut !");
	}

	public void ranconner(Commercant commercant) {
		if (traitrise < 3) {
			int argentCommercant = commercant.getArgent();
			int argentRanconner = argentCommercant * 2/10;
			commercant.perdreArgent(argentRanconner);
			gagnerArgent(argentRanconner);
			traitrise++;
			parler("Si tu veux ma protection contre les Yakuzas, il va falloir payer ! Donne moi " +
			argentRanconner + " sous ou gare à toi !");
			commercant.parler("Tout de suite grand " + getNom() + ".");
		} else {
			parler("Mince je ne peux plus ranconner personne sinon un samouraï risque de me démasquer.");
		}
	}
	
	public void faireLeGentil() {
		if (nombreConaissances < 1) {
			parler("Je ne peux faire ami ami avec personne car je ne connais personne ! Snif.");
		} else {
			int don = argent/20;
			int ami = random.nextInt(nombreConaissances);
			String nomAmi = memoire[ami].getNom();
			parler("Il faut absolument remonter ma cote de confiance. Je vais faire ami ami avec " +
					nomAmi + ".");
			parler("Bonjour l'ami ! Je voulais vous aider en vous donnant " + don + " sous.");
			memoire[ami].gagnerArgent(don);
			perdreArgent(don);
			memoire[ami].parler("Merci " + getNom() + ". Vous êtes quelqu'un de bien.");
			if (traitrise > 0) {
				traitrise--;
			} else {
				traitrise = 0;
			}
		}
	}
}
