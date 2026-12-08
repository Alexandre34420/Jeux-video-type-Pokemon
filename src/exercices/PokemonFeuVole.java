package exercices;

public class PokemonFeuVole extends PokemonFeu {

    public PokemonFeuVole (String nom) {
        super(nom);
    }
    public void setCouleur() {
        this.couleur = "jaune";
        System.out.println(this.couleur);
    }
}
