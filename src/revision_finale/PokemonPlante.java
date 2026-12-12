/*
 * ==============================================================================
 *  PokemonPlante.java : UNE CLASSE FILLE DE Pokemon
 * ==============================================================================
 *
 *  SOMMAIRE
 *    CM3 — Héritage
 *      1. L'héritage : extends
 *      3. Overriding : constructeur avec super(...) et attaquer()
 *      4. Polymorphisme : ajouter un type sans toucher aux boucles
 *
 *  Place dans le projet :
 *
 *      Object
 *        └── Pokemon
 *              ├── PokemonFeu
 *              │     └── PokemonFeuVol
 *              ├── PokemonEau
 *              └── PokemonPlante       ← ce fichier
 * ==============================================================================
 */

// ##############################################################################
// ##                                                                          ##
// ##   CM3 — HÉRITAGE                                                         ##
// ##                                                                          ##
// ##############################################################################

// ==============================================================================
// CM3 · 1. L'héritage : extends
// ==============================================================================
//
// « Un Pokémon Plante EST UN Pokémon » : PokemonPlante extends Pokemon.

public class PokemonPlante extends Pokemon {

    // ==========================================================================
    // CM3 · 3. Overriding : constructeur avec super(...) et attaquer()
    // ==========================================================================

    public PokemonPlante(String nom, int niveau, int pointsDeVie) {
        super(nom, niveau, pointsDeVie);
    }

    @Override
    public void attaquer(Pokemon cible) {
        System.out.println(nom + " lance Fouet Lianes !");
        super.attaquer(cible);
    }

    // ==========================================================================
    // CM3 · 4. Polymorphisme : ajouter un type sans toucher aux boucles
    // ==========================================================================
    //
    // Cette classe est très courte, et c'est tout l'intérêt de l'héritage et
    // du polymorphisme : pour ajouter un type au jeu, on écrit seulement ce
    // qui change (le constructeur et l'attaque).
    //
    // Dans le main, la boucle « equipe[i].attaquer(ronflex); » n'a pas besoin
    // d'être modifiée : elle marche aussi pour un PokemonPlante, sans un seul if.
}
