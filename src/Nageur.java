/*
 * ==============================================================================
 *  Nageur.java : L'INTERFACE « SAIT SURFER »
 * ==============================================================================
 *
 *  SOMMAIRE
 *    CM4 — Interfaces
 *      2. Une deuxième interface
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
 *              ├── PokemonElectrik
 *              └── PokemonDragonVol ·······> Explorateur
 *
 *      Volant     Nageur        (interfaces)
 *         └──┬──────┘                                    ← ce fichier
 *        Explorateur            (interface qui hérite des deux)
 * ==============================================================================
 */

// ##############################################################################
// ##                                                                          ##
// ##   CM4 — INTERFACES                                                       ##
// ##                                                                          ##
// ##############################################################################

// ==============================================================================
// CM4 · 2. Une deuxième interface
// ==============================================================================
//
// Implémentée par PokemonEau (tous les Pokémon Eau surfent) et par
// PokemonDragonVol (Dracolosse), à travers Explorateur.
//
// Même sans l'écrire, surfer() est public abstract.

public interface Nageur {
    void surfer();
}
