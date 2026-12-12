package exercices;

public class PokemonEau extends Pokemon {

    public String type = "Eau";

    public PokemonEau(String nom, int niveau, int pointDeVie) {
        super(nom, niveau, pointDeVie);
    }

    public void attaquer(Pokemon cible) {
        System.out.println(nom + "lance pistolet à eau");
    }
    public void getType () {
        System.out.println ("Le pokemon" + this.nom + "est de type" + this.type);
    }

}

