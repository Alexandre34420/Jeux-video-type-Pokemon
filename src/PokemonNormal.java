/*
 * ==============================================================================
 *  PokemonNormal.java : LES POKÉMON DE TYPE NORMAL
 * ==============================================================================
 *
 *  SOMMAIRE
 *    CM4 — Classes abstraites
 *      1. Pourquoi cette classe existe
 *      1. Les constructeurs du CM1, appelés avec super(...)
 *      1. Compléter le contrat : getType()
 *
 *  Place dans le projet (les ·····> sont les interfaces implémentées) :
 *
 *      Object
 *        └── Pokemon  (abstraite)
 *              ├── PokemonNormal                         ← ce fichier
 *              ├── PokemonFeu
 *              │     └── PokemonFeuVol ······> Volant
 *              ├── PokemonEau ·············> Nageur
 *              ├── PokemonPlante
 *              ├── PokemonElectrik
 *              └── PokemonDragonVol ·······> Explorateur
 *
 *      Volant     Nageur        (interfaces)
 *         └──┬──────┘
 *        Explorateur            (interface qui hérite des deux)
 * ==============================================================================
 */

// ##############################################################################
// ##                                                                          ##
// ##   CM4 — CLASSES ABSTRAITES                                               ##
// ##                                                                          ##
// ##############################################################################

// ==============================================================================
// CM4 · 1. Pourquoi cette classe existe
// ==============================================================================
//
// Depuis le CM4, Pokemon est abstraite : new Pokemon(...) est interdit.
// Évoli, Ronflex, Métamorph et MissingNo. sont de type Normal dans le jeu :
// ils sont maintenant des PokemonNormal.
//
// C'est une classe CONCRÈTE : elle complète le seul « trou » de Pokemon,
// getType(). Tout le reste (attaquer, toString, capturer…) est hérité.

public class PokemonNormal extends Pokemon {

    // ==========================================================================
    // CM4 · 1. Les constructeurs du CM1, appelés avec super(...)
    // ==========================================================================
    //
    // Les quatre constructeurs du CM1 sont toujours écrits dans Pokemon
    // (voir Pokemon.java, CM1 · 2 et 3). Une classe abstraite peut avoir des
    // constructeurs : ses filles les appellent avec super(...).
    //
    // Les constructeurs ne s'héritent pas : pour pouvoir écrire
    // new PokemonNormal("Évoli"), il faut écrire ce constructeur ici.

    public PokemonNormal() {
        super();                                   // → Pokemon() → MissingNo.
    }

    public PokemonNormal(String nom) {
        super(nom);                                // → Pokemon(String)
    }

    public PokemonNormal(String nom, int niveau, int pointsDeVie) {
        super(nom, niveau, pointsDeVie);           // → Pokemon(String, int, int)
    }

    // Le constructeur de copie : c'est Métamorph, qui copie un autre Pokémon.
    public PokemonNormal(Pokemon autre) {
        super(autre);                              // → Pokemon(Pokemon)
    }

    // ==========================================================================
    // CM4 · 1. Compléter le contrat : getType()
    // ==========================================================================

    @Override
    public String getType() {
        return "Normal";
    }

    // Pas de redéfinition d'attaquer() : un Pokémon Normal attaque avec la
    // version de Pokemon (« Ronflex attaque … »).
}
