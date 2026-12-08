package exercices;

public class PokemonEau extends Pokemon {
    public PokemonEau (String nom, int niveau, int pointDeVie) {
        super(nom, niveau, pointDeVie);
    }
    @Override
    public void attaquer(Pokemon cible) {
        System.out.println (nom + "lance pistolet à eau");
        super.attaquer (cible);
    }
}

