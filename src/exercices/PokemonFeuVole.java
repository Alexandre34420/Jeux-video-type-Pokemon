package exercices;

public class PokemonFeuVole extends PokemonFeu implements volant, nageur{

    public PokemonFeuVole (String nom) {
        super(nom);
    }
    public void setCouleur() {
        this.couleur = "jaune";
        System.out.println(this.couleur);
    }
    public void getType () {
        System.out.println ("Le pokemon" + this.nom + "est de type" + this.type);
    }
    @Override
    public void voler() {
        System.out.println("Ce pokemon vole");
    }

    public void nager () {
        System.out.println("Ce pokemon nage");
    }
}
