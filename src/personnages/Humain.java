package personnages;

public class Humain {

	private String nom;
	private String boisson;
	protected int argent;
	private int nombreConaissances = 0;
	private int nbMaxConaissances = 30;
	private Humain[] memoire = new Humain[nbMaxConaissances];
	
	public Humain(String nom, String boisson, int argent) {
		super();
		this.nom = nom;
		this.boisson = boisson;
		this.argent = argent;
	}

	public String getNom() {
		return nom;
	}

	public String getBoisson() {
		return boisson;
	}

	public int getArgent() {
		return argent;
	}

	protected void parler(String text) {
		System.out.println("(" + nom + ") " + text);
	}
	
	public void direBonjour() {
		parler("Bonjour ! Je m'appelle " + nom + " et j'aime boire du " + boisson + ".");
	}
	
	public void boire() {
		parler("Mmm, un bon verre de " + boisson + ". GLOUPS !");
	}
	
	protected void gagnerArgent(int gain) {
		argent += gain;
	}
	
	protected void perdreArgent(int perte) {
		if (perte > argent) {
			argent = 0;
		} else {
			argent -= perte;
		}
	}
	
	public void acheter(String bien, int prix) {
		String text = bien + " à " + prix + " sous.";
		if (prix > argent) {
			parler("Je n'ai plus que " + argent + " sous en poche. Je ne peux même pas m'offrir " + text);
		} else {
			parler("J'ai " + argent + " sous en poche. Je vais pouvoir m'offrir " + text);
			perdreArgent(prix);
		}
	}
	
	private void memoriser(Humain nouvConnaissance) {
		if (nombreConaissances < nbMaxConaissances) {
			memoire[nombreConaissances] = nouvConnaissance;
			nombreConaissances++;
		} else {
			for (int i = 0; i < nombreConaissances - 1; i++) {
				memoire[i] = memoire[i+1];
			}
			memoire[nombreConaissances-1] = nouvConnaissance;
		}
	}
	
	private void repondre(Humain humain) {
		humain.direBonjour();
		humain.memoriser(this);
	}
	
	public void faireConaissanceAvec(Humain humain) {
		direBonjour();
		repondre(humain);
		memoriser(humain);
	}
	
	public void listerConaissances() {
		if (nombreConaissances == 0) {
			System.out.println("Je ne connais personne, c'est si triste...");
		} else {
			System.out.print("Je connais beaucoup de monde, dont : ");
			for (int i = 0; i < nombreConaissances - 1; i++) {
				System.out.print(memoire[i].nom + ", ");
			}
			System.out.println(memoire[nombreConaissances - 1].nom);
		}
	}
}
