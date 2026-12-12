package exercices;

public class PokemonFeu extends Pokemon {
    private int flamme;
    public String type = "Feu";

    public PokemonFeu(String nom) {
        super(nom);
    }

    public PokemonFeu(String nom, int niveau, int pointsDeVie) {
        super(nom, niveau, pointsDeVie);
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

   public void attaquer(Pokemon cible) {
        System.out.println (this.nom + "lance une flamme");
    }

    public void getType () {
        System.out.println ("Le pokemon" + this.nom + "est de type" + this.type);
    }
}


