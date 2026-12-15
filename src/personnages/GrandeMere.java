
package personnages;

import java.util.Random;

public class GrandeMere extends Humain {

    private int tailleMemoire = 5;

    private Random random = new Random();

    private enum TypeHumain {
        COMMERCANT("commerçant"),
        RONIN("ronin"),
        SAMOURAI("samouraï"),
        YAKUZA("yakuza"),
        TRAITRE("traître"),
        GRANDMERE("grand-mère"),
        HABITANT("habitant");

        private String nom;

        private TypeHumain(String nom) {
            this.nom = nom;
        }
    }

    public GrandeMere(String nom, int argent) {
        super(nom, "tisane", argent);
    }

    @Override
    protected void memoriser(Humain humain) {
        if (nombreConaissances < tailleMemoire) {
            super.memoriser(humain);
        } else {
            parler("Oh ma tête ! Je ne peux plus retenir le nom d'une personne supplémentaire !");
        }
    }

    private String humainHasard() {
        TypeHumain[] types = TypeHumain.values();
        int indice = random.nextInt(types.length);
        return types[indice].nom;
    }

    public void ragoter() {
        for (Humain humain : memoire) {
            if (humain instanceof Traitre) {
                parler("Je sais que " + humain.getNom() + " est un traître. Petit chenapan !");
            } else {
                parler("Je crois que " + humain.getNom() + " est un " + humainHasard());
            }
        }
    }
}
