/*
 * ==============================================================================
 *  PokemonEau.java : UNE CLASSE FILLE DE Pokemon
 * ==============================================================================
 *
 *  SOMMAIRE
 *    CM3 — Héritage
 *      1. L'héritage : extends
 *      3. Overriding : constructeur avec super(...) et attaquer()
 *      4. Polymorphisme : un comportement de plus pour la même méthode
 *      5. DownCast : surfer(), une méthode propre à PokemonEau
 *
 *  Place dans le projet :
 *
 *      Object
 *        └── Pokemon
 *              ├── PokemonFeu
 *              │     └── PokemonFeuVol
 *              ├── PokemonEau          ← ce fichier
 *              └── PokemonPlante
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
// « Un Pokémon Eau EST UN Pokémon » : PokemonEau extends Pokemon.
// PokemonEau est une SŒUR de PokemonFeu : même mère, mais aucune des deux
// n'a ce que l'autre ajoute. Carapuce n'a pas de flamme, Salamèche ne surfe pas.

public class PokemonEau extends Pokemon {

    // ==========================================================================
    // CM3 · 3. Overriding : constructeur avec super(...) et attaquer()
    // ==========================================================================
    //
    // Pas d'attribut en plus : le constructeur ne fait qu'appeler celui de la
    // mère. Il est quand même obligatoire, car Java ne le fait pas pour nous
    // avec des paramètres.

    public PokemonEau(String nom, int niveau, int pointsDeVie) {
        super(nom, niveau, pointsDeVie);
    }

    // ==========================================================================
    // CM3 · 4. Polymorphisme : un comportement de plus pour la même méthode
    // ==========================================================================
    //
    // attaquer() a la même signature dans Pokemon, PokemonFeu, PokemonEau et
    // PokemonPlante, mais chacun l'exécute à sa façon. C'est ce qui permet,
    // dans le main, d'écrire une seule boucle :
    //   equipe[i].attaquer(ronflex);
    // et d'obtenir Flammèche, Pistolet à O ou Fouet Lianes selon le Pokémon.

    @Override
    public void attaquer(Pokemon cible) {
        System.out.println(nom + " lance Pistolet à O !");
        super.attaquer(cible);
    }

    // ==========================================================================
    // CM3 · 5. DownCast : surfer(), une méthode propre à PokemonEau
    // ==========================================================================
    //
    // surfer() n'existe pas dans Pokemon. Si Carapuce est rangé dans une
    // variable de type Pokemon (equipe[2]), on ne peut pas l'appeler
    // directement :
    //   equipe[2].surfer();              → error: cannot find symbol
    //
    // Il faut un DOWNCAST, après avoir vérifié avec instanceof :
    //   if (equipe[i] instanceof PokemonEau) {
    //       ((PokemonEau) equipe[i]).surfer();
    //   }
    // Voir le main, CM3 · 5.

    public void surfer() {
        System.out.println(nom + " surfe et fait traverser le lac à toute l'équipe !");
    }
}
