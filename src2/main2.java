public class Main {
    public static void main(String[] args) {
        Pokemon pikachu = new Pokemon("Pikachu", 25, 55);
        pikachu.afficher();
        pikachu.capturer();
        pikachu.afficher();
        System.out.println("Fiche Pokédex : " + pikachu);
    }
}
