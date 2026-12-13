* ==============================================================================
 *  Main.java : TOUTES LES NOTIONS, DANS L'ORDRE DU COURS
 * ==============================================================================
 *
 *  Lancer : dans ce dossier, javac *.java && java Main
 *           (ou ouvrir le dossier dans IntelliJ et lancer Main)
 *
 *  Chaque partie du main affiche son titre : tu retrouves dans la console
 *  les mêmes séparations que dans le code.
 *
 *  À côté des lignes, « // → ... » indique ce qui s'affiche.
 *
 *  Le projet est dans son état FINAL, après le CM4 : Pokemon est abstraite.
 *  Là où le CM1, le CM2 et le CM3 écrivaient new Pokemon(...), on crée
 *  maintenant un Pokémon d'un type précis : PokemonElectrik pour Pikachu,
 *  PokemonNormal pour Évoli, Ronflex, Métamorph et MissingNo.
 *
 *  Les lignes qui commencent par « // » et contiennent du code sont des
 *  ERREURS VOULUES : décommente-en une, lance, lis le message, puis remets
 *  le commentaire. Le message exact est écrit juste en dessous.
 *
 *  SOMMAIRE
 *    CM1 — Classes et objets
 *      1. Classe, objet, attributs
 *      2. Les constructeurs et la surcharge
 *      3. Références et constructeur de copie
 *      4. Le mot-clé this
 *      5. Les méthodes
 *    CM2 — Encapsulation et méthodes utiles
 *      1. L'encapsulation : private et public
 *      2. Les getters et les setters
 *      3. toString()
 *      4. @Override
 *      5. Comparer deux objets : == et equals()
 *      6. static
 *    CM3 — Héritage
 *      1. L'héritage : extends, protected, Object
 *      2. L'héritage à tous les niveaux
 *      3. Overriding : redéfinition, super, final
 *      4. Polymorphisme et UpCast
 *      5. DownCast et instanceof
 *    CM4 — Classes abstraites et interfaces
 *      1. Les classes abstraites
 *      2. L'implémentation des interfaces
 *      3. L'extension d'une interface, default et static
 * ==============================================================================
 */
public class Main {
    public static void main(String[] args) {

        // ######################################################################
        // ##                                                                  ##
        // ##   CM1 — CLASSES ET OBJETS                                        ##
        // ##                                                                  ##
        // ######################################################################
        titreCM("CM1 — CLASSES ET OBJETS");

        // ======================================================================
        // CM1 · 1. Classe, objet, attributs
        // ======================================================================
        // Pokemon est la classe (le moule). pikachu est un objet (un Pokémon
        // précis), créé avec new.
        // capture n'est rempli par aucun constructeur : il vaut false par défaut.
        // (Au CM1 : Pokemon pikachu = new Pokemon("Pikachu", 25, 55).
        //  Depuis le CM4, Pikachu est un PokemonElectrik : voir CM4 · 1.
        //  La variable reste de type Pokemon : c'est l'UpCast du CM3 · 4.)
        titreNotion("CM1 · 1. Classe, objet, attributs");

        Pokemon pikachu = new PokemonElectrik("Pikachu", 25, 55);
        pikachu.afficher();     // → Pikachu | Électrik | niv. 25 | PV : 55 | capturé : false

        // ======================================================================
        // CM1 · 2. Les constructeurs et la surcharge
        // ======================================================================
        // Plusieurs constructeurs portent le même nom : Java choisit d'après
        // les arguments. (Le code est dans Pokemon.java et PokemonNormal.java.)
        titreNotion("CM1 · 2. Les constructeurs et la surcharge");

        PokemonNormal inconnu = new PokemonNormal();         // constructeur par défaut
        PokemonNormal evoli = new PokemonNormal("Évoli");    // constructeur avec le nom seulement
        inconnu.afficher();     // → MissingNo. | Normal | niv. 1 | PV : 10 | capturé : false
        evoli.afficher();       // → Évoli | Normal | niv. 1 | PV : 10 | capturé : false

        // new PokemonNormal("Évoli", 25);
        //   error: no suitable constructor found for PokemonNormal(String,int)
        //   (aucun constructeur ne prend un String et un int)

        // ======================================================================
        // CM1 · 3. Références et constructeur de copie
        // ======================================================================
        // Une variable objet contient une RÉFÉRENCE vers l'objet, pas l'objet.
        titreNotion("CM1 · 3. Références et constructeur de copie");

        // Sans new : PAS de copie. alias et pikachu désignent LE MÊME objet.
        Pokemon alias = pikachu;
        alias.setNom("Pika");                   // (setNom : CM2 · 2)
        pikachu.afficher();     // → Pika | Électrik | niv. 25 | PV : 55 | capturé : false
        alias.setNom("Pikachu");                // on remet son nom

        // Avec le constructeur de copie : un NOUVEL objet, indépendant.
        PokemonNormal metamorph = new PokemonNormal(pikachu);   // Métamorph copie Pikachu
        metamorph.setNom("Métamorph");
        pikachu.afficher();     // → Pikachu | Électrik | niv. 25 | PV : 55 | capturé : false
        metamorph.afficher();   // → Métamorph | Normal | niv. 25 | PV : 55 | capturé : false

        // ======================================================================
        // CM1 · 4. Le mot-clé this
        // ======================================================================
        // Rien à lancer ici : this s'utilise DANS la classe.
        // Voir Pokemon.java, CM1 · 4 :
        //   this.nom = nom;      → l'attribut de l'objet en cours
        //   this(nom, 1, 10);    → appelle un autre constructeur de la classe
        titreNotion("CM1 · 4. Le mot-clé this (voir Pokemon.java)");

        // ======================================================================
        // CM1 · 5. Les méthodes
        // ======================================================================
        // On appelle une méthode sur un objet : objet.methode(arguments).
        titreNotion("CM1 · 5. Les méthodes");

        pikachu.capturer();                       // void : agit sur pikachu
                                                  // → Pikachu est capturé !
        int xp = pikachu.experience();            // int : on récupère le résultat
        System.out.println("Expérience de Pikachu : " + xp);
                                                  // → Expérience de Pikachu : 15625
        pikachu.attaquer(evoli);                  // un autre Pokémon en paramètre
                                                  // → Pikachu lance Tonnerre !
                                                  // → Pikachu attaque Évoli : 25 dégâts.
                                                  // → Évoli est K.O. !

        // ######################################################################
        // ##                                                                  ##
        // ##   CM2 — ENCAPSULATION ET MÉTHODES UTILES                         ##
        // ##                                                                  ##
        // ######################################################################
        titreCM("CM2 — ENCAPSULATION ET MÉTHODES UTILES");

        // ======================================================================
        // CM2 · 1. L'encapsulation : private et public
        // ======================================================================
        // Ce qui est private dans Pokemon est interdit ici, dans le main.
        titreNotion("CM2 · 1. L'encapsulation : private et public");
        System.out.println("(les lignes interdites sont en commentaire dans le code)");

        // pikachu.subirDegats(50);
        //   error: subirDegats(int) has private access in Pokemon
        //   → pour faire perdre des PV, on passe par la méthode public attaquer().

        // pikachu.id = 99;
        //   error: id has private access in Pokemon
        //   → personne ne peut changer le numéro d'un Pokémon.

        // ======================================================================
        // CM2 · 2. Les getters et les setters
        // ======================================================================
        titreNotion("CM2 · 2. Les getters et les setters");

        // Getter : LIT un attribut (il retourne la valeur).
        System.out.println(pikachu.getNom() + " est niveau " + pikachu.getNiveau());
                                                  // → Pikachu est niveau 25

        // Setter : MODIFIE un attribut, après vérification.
        pikachu.setNiveau(150);                   // → Niveau invalide : 150
        pikachu.setNiveau(26);                    // accepté, rien ne s'affiche
        System.out.println(pikachu.getNom() + " est niveau " + pikachu.getNiveau());
                                                  // → Pikachu est niveau 26

        // pikachu.setPointsDeVie(100);
        //   error: cannot find symbol
        //   → pas de setter pour les PV : c'est un choix de la classe.

        // ======================================================================
        // CM2 · 3. toString()
        // ======================================================================
        // toString() est appelée toute seule, dans les deux cas suivants.
        titreNotion("CM2 · 3. toString()");

        System.out.println(pikachu);
                                // → Pikachu | Électrik | niv. 26 | PV : 55 | capturé : true
        System.out.println("Mon starter : " + pikachu);
                                // → Mon starter : Pikachu | Électrik | niv. 26 | PV : 55 | capturé : true

        // ======================================================================
        // CM2 · 4. @Override
        // ======================================================================
        // Rien à lancer ici : @Override s'écrit dans la classe.
        // Voir Pokemon.java, CM2 · 4, au-dessus de toString() et equals().
        titreNotion("CM2 · 4. @Override (voir Pokemon.java)");

        // ======================================================================
        // CM2 · 5. Comparer deux objets : == et equals()
        // ======================================================================
        titreNotion("CM2 · 5. Comparer deux objets : == et equals()");

        PokemonNormal ronflex = new PokemonNormal("Ronflex", 30, 100);
        PokemonNormal ronflexBis = new PokemonNormal("Ronflex", 30, 100);   // deux new : deux objets
        PokemonNormal memeRonflex = ronflex;                                // pas de new : le même

        System.out.println(ronflex == ronflexBis);       // → false : deux objets différents
        System.out.println(ronflex.equals(ronflexBis));  // → true  : même contenu
        System.out.println(ronflex == memeRonflex);      // → true  : le même objet

        // Deux String : toujours equals().
        System.out.println(pikachu.getNom().equals("Pikachu"));   // → true

        // ======================================================================
        // CM2 · 6. static
        // ======================================================================
        // Le compteur appartient à la CLASSE : on l'appelle par Pokemon.
        titreNotion("CM2 · 6. static");

        System.out.println("Pokémon créés : " + Pokemon.getNombreDePokemon());
                                // → Pokémon créés : 6
                                //   (pikachu, inconnu, evoli, metamorph, ronflex, ronflexBis)

        // L'id, lui, est propre à chaque Pokémon.
        System.out.println(pikachu.getNom() + " : n° " + pikachu.getId());       // → Pikachu : n° 1
        System.out.println(metamorph.getNom() + " : n° " + metamorph.getId());   // → Métamorph : n° 4
        // La copie a reçu un NOUVEAU numéro : c'est un nouvel objet.

        // ######################################################################
        // ##                                                                  ##
        // ##   CM3 — HÉRITAGE                                                 ##
        // ##                                                                  ##
        // ######################################################################
        titreCM("CM3 — HÉRITAGE");

        // ======================================================================
        // CM3 · 1. L'héritage : extends, protected, Object
        // ======================================================================
        // PokemonFeu extends Pokemon : salameche a tout ce qu'a un Pokemon,
        // plus sa flamme.
        titreNotion("CM3 · 1. L'héritage : extends, protected, Object");

        PokemonFeu salameche = new PokemonFeu("Salamèche", 12, 39, 3);

        salameche.attiser();     // écrite dans PokemonFeu
                                 // → Salamèche attise sa flamme : 4
        salameche.capturer();    // écrite dans Pokemon : héritée
                                 // → Salamèche est capturé !
        System.out.println(salameche.getNom() + " : n° " + salameche.getId());
                                 // → Salamèche : n° 7
                                 //   id est private dans Pokemon, mais salameche en a bien un.

        // ======================================================================
        // CM3 · 2. L'héritage à tous les niveaux
        // ======================================================================
        // Dracaufeu : PokemonFeuVol → PokemonFeu → Pokemon → Object.
        titreNotion("CM3 · 2. L'héritage à tous les niveaux");

        PokemonFeuVol dracaufeu = new PokemonFeuVol("Dracaufeu", 36, 78, 9);

        dracaufeu.voler();       // écrite dans PokemonFeuVol
                                 // → Dracaufeu s'envole et survole la région !
        dracaufeu.attiser();     // écrite dans PokemonFeu (sa mère)
                                 // → Dracaufeu attise sa flamme : 10
        dracaufeu.capturer();    // écrite dans Pokemon (sa grand-mère)
                                 // → Dracaufeu est capturé !

        // L'héritage descend, il ne remonte pas :
        // salameche.voler();
        //   error: cannot find symbol
        //     symbol:   method voler()
        //     location: variable salameche of type PokemonFeu
        // pikachu.attiser();
        //   error: cannot find symbol
        //     symbol:   method attiser()
        //     location: variable pikachu of type Pokemon

        // ======================================================================
        // CM3 · 3. Overriding : redéfinition, super, final
        // ======================================================================
        // Même appel, afficher(), mais pas la même version :
        // Java cherche d'abord dans la classe de l'objet, puis remonte.
        titreNotion("CM3 · 3. Overriding : redéfinition, super, final");

        pikachu.afficher();      // version de Pokemon
                                 // → Pikachu | Électrik | niv. 26 | PV : 55 | capturé : true
        salameche.afficher();    // version de PokemonFeu (super.afficher() + une ligne)
                                 // → Salamèche | Feu | niv. 12 | PV : 39 | capturé : true
                                 // →   Flamme : 4
        dracaufeu.afficher();    // pas dans PokemonFeuVol : Java remonte à PokemonFeu
                                 // → Dracaufeu | Feu | niv. 36 | PV : 78 | capturé : true
                                 // →   Flamme : 10

        salameche.attaquer(pikachu);   // version de PokemonFeu, qui appelle super.attaquer()
                                       // → Salamèche lance Flammèche !
                                       // → Salamèche attaque Pikachu : 12 dégâts.

        // estKO() est final dans Pokemon : héritée, mais pas redéfinissable.
        System.out.println("Pikachu est K.O. ? " + pikachu.estKO());   // → Pikachu est K.O. ? false
        System.out.println("Évoli est K.O. ? " + evoli.estKO());       // → Évoli est K.O. ? true

        // ======================================================================
        // CM3 · 4. Polymorphisme et UpCast
        // ======================================================================
        // UPCAST : ranger un objet fille dans une variable du type de la mère.
        // Il est automatique : un PokemonFeu EST UN Pokemon.
        //
        // LA VARIABLE décide de ce qu'on a le DROIT d'appeler.
        // L'OBJET décide de QUELLE VERSION s'exécute.
        titreNotion("CM3 · 4. Polymorphisme et UpCast");

        Pokemon starter = salameche;   // UpCast : variable Pokemon, objet PokemonFeu
        starter.afficher();            // l'objet est un PokemonFeu : version Feu
                                       // → Salamèche | Feu | niv. 12 | PV : 39 | capturé : true
                                       // →   Flamme : 4

        // starter.attiser();
        //   error: cannot find symbol
        //     symbol:   method attiser()
        //     location: variable starter of type Pokemon
        //   → la variable est un Pokemon, et Pokemon n'a pas attiser().

        // POLYMORPHISME : un tableau Pokemon[] peut contenir tous les types,
        // et UN SEUL appel donne un comportement différent pour chacun.
        Pokemon[] equipe = new Pokemon[5];
        equipe[0] = new PokemonElectrik("Pikachu", 25, 55);
        equipe[1] = new PokemonFeu("Salamèche", 12, 39, 3);
        equipe[2] = new PokemonEau("Carapuce", 10, 44);
        equipe[3] = new PokemonPlante("Bulbizarre", 11, 45);
        equipe[4] = new PokemonFeuVol("Dracaufeu", 36, 78, 9);

        // PokemonFeu[] equipeFeu = new PokemonFeu[5];
        // equipeFeu[0] = new PokemonEau("Carapuce", 10, 44);
        //   error: incompatible types: PokemonEau cannot be converted to PokemonFeu
        //   → il faut le type de la mère commune : Pokemon[].

        System.out.println("--- L'équipe attaque Ronflex ---");
        for (int i = 0; i < equipe.length; i++) {
            equipe[i].attaquer(ronflex);   // une seule ligne, cinq comportements
        }
        // → Pikachu lance Tonnerre !
        // → Pikachu attaque Ronflex : 25 dégâts.
        // → Salamèche lance Flammèche !
        // → Salamèche attaque Ronflex : 12 dégâts.
        // → Carapuce lance Pistolet à O !
        // → Carapuce attaque Ronflex : 10 dégâts.
        // → Bulbizarre lance Fouet Lianes !
        // → Bulbizarre attaque Ronflex : 11 dégâts.
        // → Dracaufeu lance Flammèche !
        // → Dracaufeu attaque Ronflex : 36 dégâts.
        ronflex.afficher();
        // → Ronflex | Normal | niv. 30 | PV : 6 | capturé : false
        //   (100 − 25 − 12 − 10 − 11 − 36 = 6)

        System.out.println("--- Mon équipe ---");
        for (int i = 0; i < equipe.length; i++) {
            equipe[i].afficher();          // la version Feu pour Salamèche et Dracaufeu
        }

        // ======================================================================
        // CM3 · 5. DownCast et instanceof
        // ======================================================================
        // DOWNCAST : l'inverse de l'UpCast. On considère une variable Pokemon
        // comme un objet fille, pour appeler une méthode propre à la fille.
        // Il est toujours EXPLICITE : on écrit le type entre parenthèses.
        titreNotion("CM3 · 5. DownCast et instanceof");

        // equipe[2].surfer();
        //   error: cannot find symbol
        //     symbol:   method surfer()
        //     location: class Pokemon
        //   → equipe est un Pokemon[] : Java ne voit que des Pokemon.

        PokemonEau carapuce = (PokemonEau) equipe[2];   // « je sais que c'est un PokemonEau »
        carapuce.surfer();
                        // → Carapuce surfe et fait traverser le lac à toute l'équipe !
        ((PokemonEau) equipe[2]).surfer();               // la même chose, en une ligne
                        // → Carapuce surfe et fait traverser le lac à toute l'équipe !

        // Oublier les parenthèses autour du cast :
        // (PokemonEau) equipe[2].surfer();
        //   error: not a statement

        // Mauvais DownCast : ça COMPILE, mais ça PLANTE à l'exécution.
        // ((PokemonEau) equipe[1]).surfer();
        //   Exception in thread "main" java.lang.ClassCastException:
        //   class PokemonFeu cannot be cast to class PokemonEau
        //   → Salamèche n'est pas un Pokémon Eau. Le cast ne transforme pas l'objet.

        // La solution : VÉRIFIER avec instanceof avant de caster.
        System.out.println("Un lac bloque le passage.");
        for (int i = 0; i < equipe.length; i++) {
            if (equipe[i] instanceof PokemonEau) {
                ((PokemonEau) equipe[i]).surfer();
            }
        }
        // → Carapuce surfe et fait traverser le lac à toute l'équipe !

        System.out.println("La nuit tombe.");
        for (int i = 0; i < equipe.length; i++) {
            if (equipe[i] instanceof PokemonFeu) {     // vrai aussi pour Dracaufeu :
                ((PokemonFeu) equipe[i]).attiser();    // une petite-fille EST UNE PokemonFeu
            }
        }
        // → Salamèche attise sa flamme : 4
        // → Dracaufeu attise sa flamme : 10

        System.out.println("Une montagne bloque la route.");
        for (int i = 0; i < equipe.length; i++) {
            if (equipe[i] instanceof PokemonFeuVol) {
                ((PokemonFeuVol) equipe[i]).voler();
            }
        }
        // → Dracaufeu s'envole et survole la région !

        // instanceof répond true pour la classe de l'objet ET pour tous ses ancêtres.
        System.out.println(equipe[4] instanceof PokemonFeuVol);   // → true
        System.out.println(equipe[4] instanceof PokemonFeu);      // → true  (sa mère)
        System.out.println(equipe[4] instanceof Pokemon);         // → true  (sa grand-mère)
        System.out.println(equipe[1] instanceof PokemonFeuVol);   // → false (Salamèche ne vole pas)

        // ######################################################################
        // ##                                                                  ##
        // ##   CM4 — CLASSES ABSTRAITES ET INTERFACES                         ##
        // ##                                                                  ##
        // ######################################################################
        titreCM("CM4 — CLASSES ABSTRAITES ET INTERFACES");

        // ======================================================================
        // CM4 · 1. Les classes abstraites
        // ======================================================================
        // Pokemon est abstraite : on ne crée plus de « Pokémon tout court ».
        // Chaque fille concrète a complété la méthode abstraite getType().
        titreNotion("CM4 · 1. Les classes abstraites");

        // Pokemon inconnu2 = new Pokemon("MissingNo.", 1, 10);
        //   error: Pokemon is abstract; cannot be instantiated

        // Le TYPE Pokemon reste utilisable : equipe est un Pokemon[].
        // getType() est abstraite dans Pokemon, mais l'objet a toujours SA version.
        for (int i = 0; i < equipe.length; i++) {
            System.out.println(equipe[i].getNom() + " est de type " + equipe[i].getType() + ".");
        }
        // → Pikachu est de type Électrik.
        // → Salamèche est de type Feu.
        // → Carapuce est de type Eau.
        // → Bulbizarre est de type Plante.
        // → Dracaufeu est de type Feu.     (hérité de PokemonFeu)
        System.out.println(ronflex.getType());   // → Normal

        // ======================================================================
        // CM4 · 2. L'implémentation des interfaces
        // ======================================================================
        // Une interface = ce qu'un Pokémon SAIT FAIRE (Volant, Nageur).
        // Une classe a UNE mère (extends) et autant d'interfaces qu'elle veut
        // (implements).
        titreNotion("CM4 · 2. L'implémentation des interfaces");

        // Dracolosse : extends Pokemon, implements Explorateur (= Volant + Nageur).
        PokemonDragonVol dracolosse = new PokemonDragonVol("Dracolosse", 55, 91);

        // Une constante d'interface : public static final, lue par l'interface.
        System.out.println("Altitude maximale : " + Volant.ALTITUDE_MAX + " m");
                                // → Altitude maximale : 1400 m
        // Volant.ALTITUDE_MAX = 2000;
        //   error: cannot assign a value to static final variable ALTITUDE_MAX
        // Volant inconnu3 = new Volant();
        //   error: Volant is abstract; cannot be instantiated

        // Une nouvelle équipe : celle du CM3, plus Dracolosse.
        Pokemon[] nouvelleEquipe = new Pokemon[6];
        for (int i = 0; i < 5; i++) {
            nouvelleEquipe[i] = equipe[i];
        }
        nouvelleEquipe[5] = dracolosse;

        // instanceof marche avec une interface : on trouve TOUS ceux qui savent
        // surfer ou voler, quelle que soit leur classe.
        System.out.println("Un lac bloque le passage.");
        for (int i = 0; i < nouvelleEquipe.length; i++) {
            if (nouvelleEquipe[i] instanceof Nageur) {
                ((Nageur) nouvelleEquipe[i]).surfer();
            }
        }
        // → Carapuce surfe et fait traverser le lac à toute l'équipe !
        // → Dracolosse guide les bateaux perdus jusqu'au port !

        System.out.println("Une montagne de " + Volant.ALTITUDE_MAX + " m bloque le passage.");
        for (int i = 0; i < nouvelleEquipe.length; i++) {
            if (nouvelleEquipe[i] instanceof Volant) {
                ((Volant) nouvelleEquipe[i]).voler();
            }
        }
        // → Dracaufeu s'envole et survole la région !
        // → Dracolosse s'envole au-dessus des nuages !
        // (Au CM3, instanceof PokemonFeuVol ne trouvait que Dracaufeu.)

        // L'interface est un TYPE. La variable décide de ce qu'on peut appeler :
        Volant v = dracolosse;
        v.voler();              // → Dracolosse s'envole au-dessus des nuages !
        // v.attaquer(pikachu);
        //   error: cannot find symbol
        //     symbol:   method attaquer(Pokemon)
        //     location: variable v of type Volant

        // Une méthode qui attend un Volant (écrite en bas de ce fichier) :
        // elle accepte Dracaufeu ET Dracolosse, qui n'ont pas la même classe.
        survoler(dracaufeu);
        // → Direction le prochain village, par les airs.
        // → Dracaufeu s'envole et survole la région !
        survoler(dracolosse);
        // → Direction le prochain village, par les airs.
        // → Dracolosse s'envole au-dessus des nuages !
        // survoler(carapuce);
        //   error: incompatible types: PokemonEau cannot be converted to Volant

        // ======================================================================
        // CM4 · 3. L'extension d'une interface, default et static
        // ======================================================================
        // Explorateur extends Volant, Nageur : une interface qui hérite de
        // deux interfaces.
        titreNotion("CM4 · 3. L'extension d'une interface, default et static");

        System.out.println(dracolosse instanceof Explorateur);   // → true
        System.out.println(dracolosse instanceof Volant);        // → true  (Explorateur hérite de Volant)
        System.out.println(dracolosse instanceof Nageur);        // → true  (et de Nageur)
        System.out.println(dracaufeu instanceof Explorateur);    // → false (il vole, mais ne surfe pas)

        // Une méthode DEFAULT : écrite dans Explorateur, PAS dans PokemonDragonVol.
        dracolosse.partirEnExpedition();
        // → Départ en expédition !
        // → Dracolosse s'envole au-dessus des nuages !
        // → Dracolosse guide les bateaux perdus jusqu'au port !
        // → Dracolosse fait le tour du monde en 16 heures !
        // dracaufeu.partirEnExpedition();
        //   error: cannot find symbol   (Dracaufeu n'est pas un Explorateur)

        // Une méthode STATIC d'interface : appelée SEULEMENT par l'interface.
        System.out.println("Une montagne de 1200 m : " + Volant.peutFranchir(1200));
                                // → Une montagne de 1200 m : true
        System.out.println("Une montagne de 2000 m : " + Volant.peutFranchir(2000));
                                // → Une montagne de 2000 m : false
        // dracaufeu.peutFranchir(1200);
        //   error: cannot find symbol
        //     symbol:   method peutFranchir(int)
        //     location: variable dracaufeu of type PokemonFeuVol

        // ######################################################################
        // ##   FIN                                                            ##
        // ######################################################################
        titreCM("FIN");
        System.out.println("Pokémon créés : " + Pokemon.getNombreDePokemon());
                                // → Pokémon créés : 14
    }

    // --------------------------------------------------------------------------
    // CM4 · 2. Une méthode qui attend une INTERFACE.
    // Elle marche pour tout objet dont la classe implémente Volant, même une
    // classe qui sera écrite plus tard.
    // --------------------------------------------------------------------------

    public static void survoler(Volant v) {
        System.out.println("Direction le prochain village, par les airs.");
        v.voler();
    }

    // --------------------------------------------------------------------------
    // Deux petites méthodes pour afficher les titres dans la console.
    // Elles sont static (CM2 · 6) : le main est static, il n'a pas d'objet
    // Main sur lequel appeler une méthode normale.
    // --------------------------------------------------------------------------

    public static void titreCM(String titre) {
        System.out.println();
        System.out.println("##################################################");
        System.out.println("##  " + titre);
        System.out.println("##################################################");
    }

    public static void titreNotion(String titre) {
        System.out.println();
        System.out.println("=== " + titre + " ===");
    }
}

