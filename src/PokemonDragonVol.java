/*
 * ==============================================================================
 *  PokemonDragonVol.java : DRACOLOSSE, QUI VOLE ET SURFE
 * ==============================================================================
 *
 *  SOMMAIRE
 *    CM4 — Classes abstraites et interfaces
 *      1. Compléter le contrat : getType()
 *      2. Mixer héritage et interfaces
 *      3. Implémenter une interface qui en étend d'autres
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
 *              └── PokemonDragonVol ·······> Explorateur ← ce fichier
 *
 *      Volant     Nageur        (interfaces)
 *         └──┬──────┘
 *        Explorateur            (interface qui hérite des deux)
 * ==============================================================================
 */

// ##############################################################################
// ##                                                                          ##
// ##   CM4 — CLASSES ABSTRAITES ET INTERFACES                                 ##
// ##                                                                          ##
// ##############################################################################

// ==============================================================================
// CM4 · 2. Mixer héritage et interfaces
// ==============================================================================
//
// Dracolosse EST un Pokémon (extends Pokemon) et SAIT voler ET surfer.
// Au début, on écrivait :
//
//   public class PokemonDragonVol extends Pokemon implements Volant, Nageur
//
// Une seule mère, mais PLUSIEURS interfaces, séparées par des virgules.
// Il faut alors donner un corps aux méthodes de TOUTES les interfaces.
//
// Depuis CM4 · 3, il implémente Explorateur, qui regroupe Volant et Nageur :
// c'est la même chose, plus explorer().

public class PokemonDragonVol extends Pokemon implements Explorateur {

    public PokemonDragonVol(String nom, int niveau, int pointsDeVie) {
        super(nom, niveau, pointsDeVie);
    }

    @Override
    public void attaquer(Pokemon cible) {
        System.out.println(nom + " lance Draco-Rage !");
        super.attaquer(cible);
    }

    // ==========================================================================
    // CM4 · 1. Compléter le contrat : getType()
    // ==========================================================================

    @Override
    public String getType() {
        return "Dragon";
    }

    // ==========================================================================
    // CM4 · 3. Implémenter une interface qui en étend d'autres
    // ==========================================================================
    //
    // implements Explorateur → il faut écrire voler(), surfer() ET explorer().
    // Si on en oublie une, par exemple explorer() :
    //   error: PokemonDragonVol is not abstract and does not override abstract method explorer() in Explorateur
    //
    // Toutes en public : dans une interface, les méthodes sont public.

    @Override
    public void voler() {                // vient de Volant, par Explorateur
        System.out.println(nom + " s'envole au-dessus des nuages !");
    }

    @Override
    public void surfer() {               // vient de Nageur, par Explorateur
        System.out.println(nom + " guide les bateaux perdus jusqu'au port !");
    }

    @Override
    public void explorer() {             // vient d'Explorateur
        System.out.println(nom + " fait le tour du monde en 16 heures !");
    }

    // partirEnExpedition() n'est PAS écrite ici : c'est la méthode default
    // d'Explorateur. Dracolosse l'a quand même.
}
