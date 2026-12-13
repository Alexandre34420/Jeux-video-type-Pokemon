/*
 * ==============================================================================
 *  PokemonFeu.java : UNE CLASSE FILLE DE Pokemon
 * ==============================================================================
 *
 *  SOMMAIRE
 *    CM3 — Héritage
 *      1. L'héritage : extends
 *      1. Ce que PokemonFeu a en plus : flamme et attiser()
 *      3. Overriding : le constructeur et super(...)
 *      3. Overriding : redéfinir afficher() et attaquer(), super.methode()
 *      3. Overriding : surcharge ou redéfinition ?
 *    CM4 — Classes abstraites
 *      1. Compléter le contrat : getType()
 *
 *  Place dans le projet (les ·····> sont les interfaces implémentées) :
 *
 *      Object
 *        └── Pokemon  (abstraite)
 *              ├── PokemonNormal
 *              ├── PokemonFeu                            ← ce fichier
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
// ##   CM3 — HÉRITAGE                                                         ##
// ##                                                                          ##
// ##############################################################################

// ==============================================================================
// CM3 · 1. L'héritage : extends
// ==============================================================================
//
// « Un Pokémon Feu EST UN Pokémon » : c'est le test pour savoir si l'héritage
// convient. (« Un dresseur est un Pokémon » : faux, donc pas d'héritage.)
//
// « extends Pokemon » : PokemonFeu reçoit TOUT ce qu'a Pokemon (attributs et
// méthodes), et n'écrit que ce qu'il a EN PLUS. C'est comme un DLC : il ne
// contient que les nouveautés et a besoin du jeu de base.
//
// Ce fichier n'a ni setNom, ni capturer, ni experience, ni toString… et
// pourtant salameche.capturer() fonctionne : la méthode est écrite dans Pokemon.
//
// Avantage : un bug dans capturer() se corrige à UN seul endroit, dans Pokemon.
//
// Une classe n'a qu'UNE seule mère (voir PokemonFeuVol.java).

public class PokemonFeu extends Pokemon {

    // ==========================================================================
    // CM3 · 1. Ce que PokemonFeu a en plus : flamme et attiser()
    // ==========================================================================
    //
    // flamme n'existe que chez les Pokémon Feu : c'est ce que PokemonFeu a
    // EN PLUS. Il est private, avec un getter : c'est la règle du CM2 · 1 et 2.
    // On le modifie seulement avec attiser().
    //
    // Attention : NE recopie PAS nom, niveau… ici. Ils sont déjà hérités. Si
    // tu écris « protected String nom; » dans PokemonFeu, il y a DEUX nom, et
    // attiser() affiche « null attise sa flamme ».

    private int flamme;

    public int getFlamme() {
        return flamme;
    }

    // Une méthode qui n'existe que chez les Pokémon Feu.
    // Elle utilise nom, hérité de Pokemon : ça marche car nom est protected.
    public void attiser() {
        flamme++;
        System.out.println(nom + " attise sa flamme : " + flamme);
    }

    // ==========================================================================
    // CM3 · 3. Overriding : le constructeur et super(...)
    // ==========================================================================
    //
    // Les constructeurs ne s'héritent pas. La fille écrit le sien, et il DOIT
    // appeler un constructeur de la mère avec super(...) :
    //   - super(...) construit d'abord la partie Pokemon (les fondations),
    //   - puis la fille remplit ce qu'elle a en plus (l'étage) : flamme.
    //
    // super(...) doit être la PREMIÈRE instruction du constructeur. Sinon :
    //   error: call to super must be first statement in constructor
    //
    // Si on oublie super(...), Java appelle tout seul Pokemon(), sans
    // paramètre : le Pokémon s'appellerait MissingNo., niveau 1, 10 PV.
    //
    // Les trois à ne pas confondre :
    //   this(...)        → un autre constructeur de MA classe (CM1)
    //   super(...)       → un constructeur de ma MÈRE (CM3)
    //   super.methode()  → la version de la méthode écrite chez ma MÈRE (CM3)

    public PokemonFeu(String nom, int niveau, int pointsDeVie, int flamme) {
        super(nom, niveau, pointsDeVie);   // la partie Pokemon
        this.flamme = flamme;              // la partie Feu
    }

    // ==========================================================================
    // CM3 · 3. Overriding : redéfinir afficher() et attaquer(), super.methode()
    // ==========================================================================
    //
    // REDÉFINIR (overriding) : réécrire dans la fille une méthode héritée,
    // avec EXACTEMENT la même signature. On met @Override au-dessus (CM2).
    //
    // Quand on appelle salameche.afficher(), Java cherche la méthode :
    //   1. d'abord dans la classe de l'objet : PokemonFeu → trouvée, exécutée ;
    //   2. sinon, il remonte vers la mère : Pokemon, puis Object.
    //
    // super.afficher() exécute la version de la MÈRE. Ça évite de recopier
    // son code : on ajoute juste la ligne en plus.
    //
    // Piège : écrire afficher() au lieu de super.afficher() → la méthode
    // s'appelle elle-même à l'infini : StackOverflowError.

    @Override
    public void afficher() {
        super.afficher();                                    // la fiche de Pokemon
        System.out.println("  Flamme : " + flamme);          // + la ligne Feu
    }

    @Override
    public void attaquer(Pokemon cible) {
        System.out.println(nom + " lance Flammèche !");      // en plus
        super.attaquer(cible);                               // l'attaque de Pokemon
    }

    // ==========================================================================
    // CM3 · 3. Overriding : surcharge ou redéfinition ?
    // ==========================================================================
    //
    //                  SURCHARGE (CM1)               REDÉFINITION (CM3)
    //   Où ?           dans la même classe           dans une classe fille
    //   Nom            le même                       le même
    //   Paramètres     DIFFÉRENTS                    EXACTEMENT les mêmes
    //   Exemple        Pokemon() / Pokemon(String)   attaquer(Pokemon cible)
    //
    // Piège : changer le type du paramètre, c'est une SURCHARGE, pas une
    // redéfinition. @Override le détecte :
    //
    //   @Override
    //   public void attaquer(PokemonFeu cible) { ... }
    //   → error: method does not override or implement a method from a supertype
    //
    // Et une méthode final de la mère ne peut pas être redéfinie :
    //
    //   @Override
    //   public boolean estKO() { return false; }
    //   → error: estKO() in PokemonFeu cannot override estKO() in Pokemon
    //       overridden method is final

    // ##########################################################################
    // ##                                                                      ##
    // ##   CM4 — CLASSES ABSTRAITES                                           ##
    // ##                                                                      ##
    // ##########################################################################

    // ==========================================================================
    // CM4 · 1. Compléter le contrat : getType()
    // ==========================================================================
    //
    // getType() est ABSTRAITE dans Pokemon : elle n'a pas de corps. PokemonFeu
    // est une classe CONCRÈTE (on peut faire new PokemonFeu(...)), donc elle
    // DOIT lui donner un corps. Toujours en public, avec @Override.
    //
    // PokemonFeuVol n'a pas besoin de l'écrire : il hérite de celle-ci.

    @Override
    public String getType() {
        return "Feu";
    }
}
