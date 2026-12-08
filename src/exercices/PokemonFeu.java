package exercices;

public class PokemonFeu extends Pokemon {
    private int flamme;

    public PokemonFeu(String nom) {
        super(nom);
    }

    public PokemonFeu (int flamme) {
        this.flamme = flamme;
    }
    public int getFlamme() {
        return flamme;
    }

    public void setCouleur() {
        this.couleur = "rouge";
        System.out.println(this.couleur);
    }

    public void attiserFlamme() {
        flamme++;
    }

    @Override
    public void afficher() {
        System.out.println("C'est un pokemon feu, il s'appelle : " + this.nom);
    }
    public void afficher2() {
        super.afficher();
    }

    @Override
    public void attaquer(Pokemon cible) {
        System.out.println (this.nom + "lance une flamme");
        super.attaquer(cible);
    }
}


