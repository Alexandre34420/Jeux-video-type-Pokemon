package exercices;

public class Main {
    public static void main(String[] args) {
    PokemonFeu salameche = new PokemonFeu("salameche");
    Pokemon carapuce = new Pokemon ("carapuce");
    PokemonFeuVole dracaufeu = new PokemonFeuVole("dracaufeu");
    salameche.afficher();
    salameche.setNom("salameche");
    salameche.afficher2();
    salameche.couleur = "rouge";
    carapuce.couleur = "bleu";
    dracaufeu.setCouleur();
    System.out.println (salameche.couleur);
    System.out.println (carapuce.couleur);

    String chiffre1 = "jaune";
    String chiffre2 = "jaune";

    System.out.println (chiffre1.equals(chiffre2));
    System.out.println (chiffre1 == chiffre2);

    }
}
