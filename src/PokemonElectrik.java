/*
 * ==============================================================================
 *  PokemonElectrik.java : LES POKÉMON DE TYPE ÉLECTRIK (Pikachu)
 * ==============================================================================
 *
 *  SOMMAIRE
 *    CM3 — Héritage
 *      3. Overriding : constructeur avec super(...) et attaquer()
 *    CM4 — Classes abstraites
 *      1. Compléter le contrat : getType()
 *
 *  Place dans le projet (les ·····> sont les interfaces implémentées) :
 *
 *      Object
 *        └── Pokemon  (abstraite)
 *              ├── PokemonNormal
 *              ├── PokemonFeu
 *              │     └── PokemonFeuVol ······> Volant
 *              ├── PokemonEau ·············> Nageur
 *              ├── PokemonPlante
 *              ├── PokemonElectrik                       ← ce fichier
 *              └── PokemonDragonVol ·······> Explorateur
 *
 *      Volant     Nageur        (interfaces)
 *         └──┬──────┘
 *        Explorateur            (interface qui hérite des deux)
 * ==============================================================================
 */

// Au CM1, Pikachu était un « Pokémon tout court » : new Pokemon("Pikachu", 25, 55).
// Depuis que Pokemon est abstraite (CM4), il lui faut une classe de son type.

// ##############################################################################
// ##                                                                          ##
// ##   CM3 — HÉRITAGE                                                         ##
// ##                                                                          ##
// ##############################################################################

public class PokemonElectrik extends Pokemon {

    // ==========================================================================
    // CM3 · 3. Overriding : constructeur avec super(...) et attaquer()
    // ==========================================================================

    public PokemonElectrik(String nom, int niveau, int pointsDeVie) {
        super(nom, niveau, pointsDeVie);
    }

    @Override
    public void attaquer(Pokemon cible) {
        System.out.println(nom + " lance Tonnerre !");
        super.attaquer(cible);
    }

    // ##########################################################################
    // ##                                                                      ##
    // ##   CM4 — CLASSES ABSTRAITES                                           ##
    // ##                                                                      ##
    // ##########################################################################

    // ==========================================================================
    // CM4 · 1. Compléter le contrat : getType()
    // ==========================================================================
    //
    // Si on met cette méthode en commentaire :
    //   error: PokemonElectrik is not abstract and does not override abstract method getType() in Pokemon
    // Une fille concrète DOIT donner un corps à toutes les méthodes abstraites.

    @Override
    public String getType() {
        return "Électrik";
    }
}
