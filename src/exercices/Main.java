package exercices;


public class Main {
    public static void main(String[] args) {
        Pokemon[] equipe = new Pokemon[5];
        equipe[0] = new PokemonPlante ("Ronflex", 12, 33);
        equipe[1] = new PokemonFeu("Salamèche", 12, 39);
        equipe[2] = new PokemonEau("Carapuce", 10, 44);
        equipe[3] = new PokemonPlante("Bulbizarre", 11, 45);
        equipe[4] = new PokemonFeu("Dracaufeu", 36, 78);

        Pokemon ronflex = new PokemonPlante("Ronflex", 30, 100);
        for (int i = 0; i < 5; i++) {
            equipe[i].attaquer(ronflex);
            equipe[i].getType();
        }
        ronflex.afficher();

        System.out.println("--- Mon équipe ---");
        for (int i = 0; i < equipe.length; i++) {
            equipe[i].afficher();
        }
        PokemonFeuVole dracaufeu = new PokemonFeuVole("Dracaufeu");
        dracaufeu.nager();
        dracaufeu.voler();
    }
}