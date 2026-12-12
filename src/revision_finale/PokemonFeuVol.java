/*
 * ==============================================================================
 *  PokemonFeuVol.java : UNE PETITE-FILLE DE Pokemon (Dracaufeu)
 * ==============================================================================
 *
 *  SOMMAIRE
 *    CM3 — Héritage
 *      2. L'héritage à tous les niveaux
 *      2. Une seule mère
 *      3. Overriding : le constructeur et super(...)
 *      3. Overriding : où Java trouve attaquer() et afficher()
 *
 *  Place dans le projet :
 *
 *      Object
 *        └── Pokemon
 *              ├── PokemonFeu
 *              │     └── PokemonFeuVol   ← ce fichier
 *              ├── PokemonEau
 *              └── PokemonPlante
 * ==============================================================================
 */

// ##############################################################################
// ##                                                                          ##
// ##   CM3 — HÉRITAGE                                                         ##
// ##                                                                          ##
// ##############################################################################

// ==============================================================================
// CM3 · 2. L'héritage à tous les niveaux
// ==============================================================================
//
// Une fille peut elle-même avoir des filles. PokemonFeuVol hérite de
// PokemonFeu, qui hérite de Pokemon. Dracaufeu reçoit donc TOUT ce qui est
// au-dessus de lui :
//   - de Pokemon     : nom, niveau, capturer(), toString(), estKO()…
//   - de PokemonFeu  : flamme, attiser(), le afficher() et le attaquer() Feu
//   - et il ajoute   : voler()
//
// L'héritage DESCEND, il ne remonte jamais :
//   dracaufeu.attiser()   → OK, attiser est écrite au-dessus de lui
//   salameche.voler()     → error: cannot find symbol   (voler est en dessous)
//   pikachu.attiser()     → error: cannot find symbol
//
// Une méthode s'écrit dans la classe la plus haute où elle est vraie pour
// TOUTES les descendantes. voler() n'est pas dans Pokemon : sinon Pikachu
// pourrait voler.
//
// protected marche pour toutes les descendantes : voler() peut lire nom,
// alors que nom est déclaré deux étages plus haut.

// ==============================================================================
// CM3 · 2. Une seule mère
// ==============================================================================
//
// En Java, une classe a UNE et UNE SEULE mère. On ne peut pas écrire :
//
//   public class PokemonFeuVol extends PokemonFeu, PokemonVol { ... }
//   → error: '{' expected
//
// C'est pour ça que Dracaufeu est un PokemonFeu qui SAIT voler, et pas un
// mélange de deux classes.

public class PokemonFeuVol extends PokemonFeu {

    // ==========================================================================
    // CM3 · 3. Overriding : le constructeur et super(...)
    // ==========================================================================
    //
    // super(...) appelle le constructeur de la mère DIRECTE : PokemonFeu, qui
    // prend 4 paramètres. PokemonFeu appelle à son tour celui de Pokemon.
    // On construit donc de bas en haut, étage par étage :
    //   Pokemon (nom, niveau, PV) → PokemonFeu (flamme) → PokemonFeuVol (rien de plus)

    public PokemonFeuVol(String nom, int niveau, int pointsDeVie, int flamme) {
        super(nom, niveau, pointsDeVie, flamme);
    }

    // Ce que PokemonFeuVol a en plus.
    public void voler() {
        System.out.println(nom + " s'envole et survole la région !");
    }

    // ==========================================================================
    // CM3 · 3. Overriding : où Java trouve attaquer() et afficher()
    // ==========================================================================
    //
    // PokemonFeuVol ne redéfinit ni attaquer() ni afficher().
    // Pour dracaufeu.attaquer(ronflex), Java cherche :
    //   1. dans PokemonFeuVol → pas là ;
    //   2. il remonte dans PokemonFeu → trouvée : « Dracaufeu lance Flammèche ! »
    //
    // Pour dracaufeu.capturer() : PokemonFeuVol → PokemonFeu → Pokemon, trouvée.
}
