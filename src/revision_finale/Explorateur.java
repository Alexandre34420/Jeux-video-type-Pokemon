/*
 * ==============================================================================
 *  Explorateur.java : UNE INTERFACE QUI HÉRITE DE DEUX INTERFACES
 * ==============================================================================
 *
 *  SOMMAIRE
 *    CM4 — Extension d'une interface
 *      3. L'héritage entre interfaces : extends Volant, Nageur
 *      3. Une méthode default : partirEnExpedition()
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
 *         └──┬──────┘
 *        Explorateur            (interface qui hérite des deux)← ce fichier
 * ==============================================================================
 */

// ##############################################################################
// ##                                                                          ##
// ##   CM4 — EXTENSION D'UNE INTERFACE                                        ##
// ##                                                                          ##
// ##############################################################################

// ==============================================================================
// CM4 · 3. L'héritage entre interfaces : extends Volant, Nageur
// ==============================================================================
//
// Une interface peut hériter d'UNE ou de PLUSIEURS interfaces. Elle reçoit
// leurs constantes et leurs méthodes abstraites.
//
// Explorateur reçoit voler() (de Volant) et surfer() (de Nageur), et ajoute
// explorer(). Une classe qui implémente Explorateur doit donc écrire les TROIS.
//
//   Qui         Avec qui    Mot-clé      Combien
//   Classe      Classe      extends      UNE seule
//   Classe      Interface   implements   plusieurs
//   Interface   Interface   extends      plusieurs   ← ici
//
// Avec implements à la place de extends : error: '{' expected
// (une interface n'implémente rien : elle n'a pas de corps).
//
// Un Explorateur EST AUSSI un Volant et un Nageur :
//   dracolosse instanceof Volant → true

public interface Explorateur extends Volant, Nageur {
    void explorer();

    // ==========================================================================
    // CM4 · 3. Une méthode default : partirEnExpedition()
    // ==========================================================================
    //
    // Depuis Java 8 : une méthode AVEC un corps, dans une interface. Les
    // classes qui implémentent Explorateur l'ont SANS l'écrire.
    //
    // Elle appelle les méthodes abstraites : c'est l'OBJET qui dira comment il
    // vole, surfe et explore (polymorphisme). Elle ne peut pas utiliser nom :
    // une interface n'a pas d'attribut.
    //
    // À quoi ça sert (d'après le cours) : ajouter une méthode à une interface
    // sans casser les classes qui l'implémentent déjà.
    //
    // Sans le mot default : error: interface abstract methods cannot have body

    default void partirEnExpedition() {
        System.out.println("Départ en expédition !");
        voler();
        surfer();
        explorer();
    }
}
