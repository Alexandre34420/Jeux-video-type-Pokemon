/*
 * ==============================================================================
 *  Volant.java : L'INTERFACE « SAIT VOLER »
 * ==============================================================================
 *
 *  SOMMAIRE
 *    CM4 — Interfaces
 *      2. Une interface : un contrat purement abstrait
 *      2. Une constante d'interface : ALTITUDE_MAX
 *      3. Une méthode static d'interface : peutFranchir()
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
 *      Volant     Nageur        (interfaces)    ← ce fichier : Volant
 *         └──┬──────┘
 *        Explorateur            (interface qui hérite des deux)
 * ==============================================================================
 */

// ##############################################################################
// ##                                                                          ##
// ##   CM4 — INTERFACES                                                       ##
// ##                                                                          ##
// ##############################################################################

// ==============================================================================
// CM4 · 2. Une interface : un contrat purement abstrait
// ==============================================================================
//
//   Classe concrète  → tout a un corps                  (PokemonFeu)
//   Classe abstraite → une partie a un corps, pas tout  (Pokemon)
//   INTERFACE        → RIEN n'a de corps (contrat pur)  (Volant)
//
// Une interface dit ce qu'un objet SAIT FAIRE (« sait voler »), jamais
// comment. L'héritage dit ce qu'il EST (« est un Pokémon Feu »).
//
// Une interface :
//   - ne contient que des constantes et des méthodes abstraites (+ les
//     exceptions default et static du CM4 · 3) ;
//   - n'a ni attribut d'objet, ni constructeur ;
//   - ne s'instancie pas : new Volant() → error: Volant is abstract; cannot be instantiated
//   - sert de TYPE : Volant v = dracaufeu; et public static void survoler(Volant v).
//
// Une classe l'utilise avec « implements » (voir PokemonFeuVol.java et
// PokemonDragonVol.java), et doit alors donner un corps à voler().
//
// Ici, Volant a DEUX implémentations : Dracaufeu et Dracolosse ne volent pas
// de la même façon. Même contrat, deux manières de le remplir.

public interface Volant {

    // ==========================================================================
    // CM4 · 2. Une constante d'interface : ALTITUDE_MAX
    // ==========================================================================
    //
    // Même sans l'écrire, elle est public static final : une CONSTANTE.
    // On la lit par le nom de l'interface : Volant.ALTITUDE_MAX.
    // Volant.ALTITUDE_MAX = 2000; → error: cannot assign a value to static final variable ALTITUDE_MAX
    // (1400 m : l'altitude que peut atteindre Dracaufeu, d'après le Pokédex.)

    int ALTITUDE_MAX = 1400;

    // Même sans l'écrire, cette méthode est public abstract.
    // Les classes qui l'implémentent doivent donc l'écrire en PUBLIC.
    void voler();

    // ==========================================================================
    // CM4 · 3. Une méthode static d'interface : peutFranchir()
    // ==========================================================================
    //
    // Depuis Java 8. Elle appartient à l'INTERFACE, pas aux objets : c'est un
    // outil lié au concept « voler ».
    //
    // Elle s'appelle SEULEMENT par le nom de l'interface :
    //   Volant.peutFranchir(1200)       → OK
    //   dracaufeu.peutFranchir(1200)    → error: cannot find symbol
    // Différence avec le CM2 : une méthode static de CLASSE peut aussi être
    // appelée par un objet (pikachu.getNombreDePokemon() compile).

    static boolean peutFranchir(int altitude) {
        return altitude <= ALTITUDE_MAX;
    }
}
