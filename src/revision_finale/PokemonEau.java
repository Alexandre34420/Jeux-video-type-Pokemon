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
 *    CM4 — Classes abstraites et interfaces
 *      1. Compléter le contrat : getType()
 *      2. Implémenter une interface : implements Nageur
 *
 *  Place dans le projet (les ·····> sont les interfaces implémentées) :
 *
 *      Object
 *        └── Pokemon  (abstraite)
 *              ├── PokemonNormal
 *              ├── PokemonFeu
 *              │     └── PokemonFeuVol ······> Volant
 *              ├── PokemonEau ·············> Nageur      ← ce fichier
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
// CM3 · 1. L'héritage : extends
// ==============================================================================
//
// « Un Pokémon Eau EST UN Pokémon » : PokemonEau extends Pokemon.
// PokemonEau est une SŒUR de PokemonFeu : même mère, mais aucune des deux
// n'a ce que l'autre ajoute. Carapuce n'a pas de flamme, Salamèche ne surfe pas.

// « implements Nageur » : voir CM4 · 2, en bas du fichier.
public class PokemonEau extends Pokemon implements Nageur {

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

    // @Override : depuis le CM4, surfer() vient de l'interface Nageur.
    @Override
    public void surfer() {
        System.out.println(nom + " surfe et fait traverser le lac à toute l'équipe !");
    }

    // ##########################################################################
    // ##                                                                      ##
    // ##   CM4 — CLASSES ABSTRAITES ET INTERFACES                             ##
    // ##                                                                      ##
    // ##########################################################################

    // ==========================================================================
    // CM4 · 1. Compléter le contrat : getType()
    // ==========================================================================
    //
    // getType() est abstraite dans Pokemon : une classe concrète doit lui
    // donner un corps.

    @Override
    public String getType() {
        return "Eau";
    }

    // ==========================================================================
    // CM4 · 2. Implémenter une interface : implements Nageur
    // ==========================================================================
    //
    // Tous les Pokémon Eau savent surfer : PokemonEau implémente Nageur. La
    // méthode surfer(), écrite plus haut, est le corps de ce contrat.
    //
    // Le DownCast du CM3 vers PokemonEau marche toujours. Mais depuis le CM4,
    // on peut aussi chercher « tous ceux qui savent surfer », quelle que soit
    // leur classe : if (equipe[i] instanceof Nageur). Ça trouve Carapuce ET
    // Dracolosse (voir le main, CM4 · 2).
}
