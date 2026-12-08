public class Main {
    public static void main(String[] args) {
        Pokemon[] equipe = new Pokemon[5];
        equipe[0] = new Pokemon("Pikachu", 25, 55);
        equipe[1] = new PokemonFeu("Salamèche", 12, 39, 3);
        equipe[2] = new PokemonEau("Carapuce", 10, 44);
        equipe[3] = new PokemonPlante("Bulbizarre", 11, 45);
        equipe[4] = new PokemonFeuVol("Dracaufeu", 36, 78, 9);

        Pokemon ronflex = new Pokemon("Ronflex", 30, 100);
        for (int i = 0; i < 5; i++) {
            equipe[i].attaquer(ronflex);
        }
        ronflex.afficher();

        System.out.println("--- Mon équipe ---");
        for (int i = 0; i < equipe.length; i++) {
            equipe[i].afficher();
        }
    }
}