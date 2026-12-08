public class PokemonPlante extends Pokemon {

    public PokemonPlante(String nom, int niveau, int pointsDeVie) {
        super(nom, niveau, pointsDeVie);
    }

    @Override
    public void attaquer(Pokemon cible) {
        System.out.println(nom + " lance Fouet Lianes !");
        super.attaquer(cible);
    }
}