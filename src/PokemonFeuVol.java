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
 *    CM4 — Interfaces
 *      2. Mixer héritage et interface : extends PokemonFeu implements Volant
 *
 *  Place dans le projet (les ·····> sont les interfaces implémentées) :
 *
 *      Object
 *        └── Pokemon  (abstraite)
 *              ├── PokemonNormal
 *              ├── PokemonFeu
 *              │     └── PokemonFeuVol ······> Volant    ← ce fichier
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
// mélange de deux classes. La solution du CM4 : une INTERFACE, Volant.

// « implements Volant » : voir CM4 · 2, en bas du fichier.
public class PokemonFeuVol extends PokemonFeu implements Volant {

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

    // Ce que PokemonFeuVol a en plus. @Override : voler() vient de
    // l'interface Volant (CM4 · 2, en bas du fichier).
    @Override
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

    // ##########################################################################
    // ##                                                                      ##
    // ##   CM4 — INTERFACES                                                   ##
    // ##                                                                      ##
    // ##########################################################################

    // ==========================================================================
    // CM4 · 2. Mixer héritage et interface : extends PokemonFeu implements Volant
    // ==========================================================================
    //
    // Au CM3, « extends PokemonFeu, PokemonVol » était refusé : une seule mère.
    // Au CM4, Volant est une INTERFACE (un contrat : « sait voler »), et une
    // classe peut avoir UNE mère ET des interfaces :
    //
    //   public class PokemonFeuVol extends PokemonFeu implements Volant
    //
    //   extends PokemonFeu   → ce qu'il EST (une seule mère)
    //   implements Volant    → ce qu'il SAIT FAIRE (autant d'interfaces qu'on veut)
    //
    //   - extends s'écrit AVANT implements. Dans l'autre ordre : error: '{' expected
    //   - implémenter Volant = donner un corps à voler(), en PUBLIC. Sans public :
    //     error: voler() in PokemonFeuVol cannot implement voler() in Volant
    //       attempting to assign weaker access privileges; was public
    //
    // Dracaufeu peut donc aller là où on attend un Pokemon (dans Pokemon[]),
    // ET là où on attend un Volant (survoler(Volant v), dans le main).
}
