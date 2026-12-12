
package exercices;

public class PokemonPlante extends Pokemon {

    public String type = "Plante";

    public PokemonPlante(String nom, int niveau, int pointsDeVie) {
        super(nom, niveau, pointsDeVie);
    }

    public void attaquer(Pokemon cible) {
        System.out.println(nom + " lance Fouet Lianes !");
    }

    public void getType() {
        System.out.println("Le pokemon" + this.nom + "est de type" + this.type);
    }
}