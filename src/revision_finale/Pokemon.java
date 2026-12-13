/*
 * ==============================================================================
 *  Pokemon.java : LA CLASSE MÈRE DE TOUT LE PROJET
 * ==============================================================================
 *
 *  Ce fichier est rangé dans l'ordre du cours : CM1, CM2, CM3, puis CM4, et
 *  dans chaque CM, notion par notion.
 *
 *  Le code est celui de la FIN du projet, après le CM4 : Pokemon est
 *  ABSTRAITE (CM4 · 1). On ne peut donc plus écrire new Pokemon(...) :
 *  là où le CM1, le CM2 et le CM3 le faisaient, on crée maintenant un
 *  Pokémon d'un type précis (PokemonNormal, PokemonElectrik…).
 *
 *  Java se moque de l'ordre des attributs et des méthodes dans une classe :
 *  on a donc le droit de les ranger dans l'ordre des notions.
 *
 *  SOMMAIRE
 *    CM1 — Classes et objets
 *      1. Classe, objet, attributs
 *      2. Les constructeurs et la surcharge
 *      3. Le constructeur de copie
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
 *      1. L'héritage : protected et Object
 *      3. Overriding : final
 *    CM4 — Classes abstraites et interfaces
 *      1. La classe abstraite et la méthode abstraite getType()
 *
 *  La suite du CM3 et du CM4 est dans les classes filles (PokemonNormal,
 *  PokemonFeu, PokemonFeuVol, PokemonEau, PokemonPlante, PokemonElectrik,
 *  PokemonDragonVol) et dans les interfaces (Volant, Nageur, Explorateur).
 *
 *  Règle du projet : les points de vie ne dépassent jamais 100.
 * ==============================================================================
 */

// CM3 · Héritage : on n'écrit pas « extends », donc la mère de Pokemon est Object.
// Écrire « public abstract class Pokemon extends Object » reviendrait exactement au même.
//
// CM4 · Classes abstraites : le mot abstract interdit new Pokemon(...).
// Voir la section CM4 · 1, tout en bas du fichier.
public abstract class Pokemon {

    // ##########################################################################
    // ##                                                                      ##
    // ##   CM1 — CLASSES ET OBJETS                                            ##
    // ##                                                                      ##
    // ##########################################################################

    // ==========================================================================
    // CM1 · 1. Classe, objet, attributs
    // ==========================================================================
    //
    // Une CLASSE est une description générale : la page du Pokédex qui dit
    // qu'un Pokémon a un nom, un niveau, des PV.
    // Un OBJET (ou instance) est un Pokémon précis, fabriqué avec « new » :
    // ton Pikachu à toi.
    //
    // Les ATTRIBUTS sont les informations / variables que CHAQUE objet possède. Chaque
    // Pokémon a son propre nom, son propre niveau, ses propres PV.
    //
    // Un attribut qu'on ne remplit pas a une VALEUR PAR DÉFAUT :
    //   int → 0      boolean → false      String (et tout objet) → null
    // C'est le cas de « capture » : un Pokémon qui apparaît est sauvage (false).
    //
    // Le mot « protected » devant les attributs : voir CM3 · 1 plus bas.

    protected String nom;
    protected int niveau;
    protected int pointsDeVie;
    protected boolean capture;

    // ==========================================================================
    // CM1 · 2. Les constructeurs et la surcharge
    // ==========================================================================
    //
    // Un CONSTRUCTEUR sert à créer un objet et à remplir ses attributs.
    //   - il porte le nom de la classe ;
    //   - il n'a PAS de type de retour (même pas void) ;
    //   - il est appelé par « new » : au CM1, new Pokemon("Pikachu", 25, 55).
    //
    // Si on n'écrit AUCUN constructeur, Java en offre un vide : Pokemon() { }.
    // Dès qu'on en écrit un, ce cadeau disparaît.
    //
    // SURCHARGE : plusieurs constructeurs avec le même nom, mais des paramètres
    // différents (en nombre ou en type). Java choisit le bon d'après les
    // arguments de l'appel. Au CM1, on écrivait :
    //   new Pokemon()                   → Pokemon()
    //   new Pokemon("Évoli")            → Pokemon(String)
    //   new Pokemon("Pikachu", 25, 55)  → Pokemon(String, int, int)
    //
    // Depuis le CM4, Pokemon est abstraite : ces constructeurs existent
    // toujours, mais ce sont les classes filles qui les appellent avec
    // super(...). Exemple : new PokemonNormal("Évoli") appelle
    // super("Évoli"), donc Pokemon(String). Voir PokemonNormal.java.

    // Constructeur par défaut (sans paramètre) : un Pokémon dont on ne sait rien.
    public Pokemon() {
        this("MissingNo.", 1, 10);     // this(...) : voir CM1 · 4
    }

    // Un œuf : on ne connaît que le nom.
    public Pokemon(String nom) {
        this(nom, 1, 10);
    }

    // Constructeur d'initialisation : on donne toutes les valeurs d'un coup.
    // C'est le seul qui fait vraiment le travail : les autres l'appellent.
    public Pokemon(String nom, int niveau, int pointsDeVie) {
        this.nom = nom;                 // this.nom : voir CM1 · 4
        this.niveau = niveau;
        this.pointsDeVie = pointsDeVie;
        nombreDePokemon++;              // CM2 · 6 (static) : le compteur augmente
        this.id = nombreDePokemon;      // CM2 · 6 (static) : ce Pokémon garde son numéro
    }

    // ==========================================================================
    // CM1 · 3. Le constructeur de copie
    // ==========================================================================
    //
    // Une variable objet ne contient PAS l'objet : elle contient une
    // RÉFÉRENCE vers lui (son adresse en mémoire).
    //
    //   Pokemon alias = pikachu;     → PAS de copie ! Deux variables, UN objet.
    //                                  Modifier alias, c'est modifier pikachu.
    //   Pokemon copie = new PokemonNormal(pikachu);
    //                                → un NOUVEL objet, avec les mêmes valeurs.
    //                                  Le modifier ne touche pas pikachu.
    //                                  (Au CM1 : new Pokemon(pikachu). C'est
    //                                  Métamorph, qui copie un autre Pokémon.)
    //
    // Pour savoir combien d'objets existent : compte les « new ».

    public Pokemon(Pokemon autre) {
        this(autre.nom, autre.niveau, autre.pointsDeVie);
    }

    // ==========================================================================
    // CM1 · 4. Le mot-clé this
    // ==========================================================================
    //
    // this a deux usages, à ne pas confondre :
    //
    //   this.nom      → l'attribut de l'objet en cours (« MON nom »).
    //                   Obligatoire quand un paramètre porte le même nom :
    //                   dans « nom = nom; », les deux « nom » sont le
    //                   paramètre, et l'attribut n'est jamais rempli (bug !).
    //
    //   this(...)     → appelle un AUTRE constructeur de la même classe.
    //                   Uniquement dans un constructeur, en PREMIÈRE ligne.
    //
    // Exemples juste au-dessus : Pokemon(), Pokemon(String) et
    // Pokemon(Pokemon) utilisent this(...), et Pokemon(String, int, int)
    // utilise this.nom.

    // ==========================================================================
    // CM1 · 5. Les méthodes
    // ==========================================================================
    //
    // Les attributs disent ce qu'un Pokémon EST, les méthodes ce qu'il FAIT.
    // Une méthode s'appelle sur un objet précis : pikachu.capturer().
    //
    //   visibilité typeDeRetour nomMethode(paramètres) { ... }
    //
    //   void  → la méthode ne retourne rien (elle agit ou affiche).
    //   int, boolean, String… → elle DOIT se terminer par « return valeur; ».

    // void, sans paramètre : modifie l'objet.
    public void capturer() {
        capture = true;
        System.out.println(nom + " est capturé !");
    }

    // Retourne un int : on récupère le résultat dans le main.
    public int experience() {
        return niveau * niveau * niveau;
    }

    // Prend un autre Pokémon en paramètre.
    // Cette méthode est REDÉFINIE dans PokemonFeu, PokemonEau et PokemonPlante (CM3).
    public void attaquer(Pokemon cible) {
        System.out.println(nom + " attaque " + cible.nom + " : " + niveau + " dégâts.");
        boolean ko = cible.subirDegats(niveau);   // subirDegats est private : voir CM2 · 1
        if (ko) {
            System.out.println(cible.nom + " est K.O. !");
        }
    }

    // afficher() appelle toString() : voir CM2 · 3.
    // Elle est REDÉFINIE dans PokemonFeu (CM3).
    public void afficher() {
        System.out.println(this.toString());
    }

    // ##########################################################################
    // ##                                                                      ##
    // ##   CM2 — ENCAPSULATION ET MÉTHODES UTILES                             ##
    // ##                                                                      ##
    // ##########################################################################

    // ==========================================================================
    // CM2 · 1. L'encapsulation : private et public
    // ==========================================================================
    //
    // Encapsuler, c'est CACHER ce qui ne regarde que l'objet, et ne montrer
    // que ce qui est utile aux autres.
    //
    //   Visibilité   La classe   Ses filles   Le reste du programme
    //   private      oui         NON          non
    //   (rien)       oui         seulement si même package (même dossier)
    //   protected    oui         OUI          non (voir CM3 · 1)
    //   public       oui         oui          oui
    //
    // La règle du cours : les attributs en private, les méthodes utiles au
    // reste du programme en public.
    //
    // Exemple : subirDegats est private. Le main ne peut pas faire perdre des
    // PV à un Pokémon comme il veut : il doit passer par attaquer().
    //   pikachu.subirDegats(50);  dans le main
    //   → error: subirDegats(int) has private access in Pokemon
    //
    // Attention : private veut dire « réservé à la CLASSE », pas à l'objet.
    // Dans attaquer(), on a donc le droit d'écrire cible.subirDegats(...)
    // et cible.nom, même si cible est un autre Pokémon.

    private boolean subirDegats(int degats) {
        pointsDeVie = pointsDeVie - degats;
        if (pointsDeVie < 0) {
            pointsDeVie = 0;
        }
        return pointsDeVie == 0;
    }

    // ==========================================================================
    // CM2 · 2. Les getters et les setters
    // ==========================================================================
    //
    // Un attribut private ne se lit pas depuis le main. On ouvre une porte
    // contrôlée :
    //
    //   GETTER : LIT un attribut.      public int getNiveau() { return niveau; }
    //            Il RETOURNE la valeur (il ne l'affiche pas).
    //
    //   SETTER : MODIFIE un attribut.  public void setNiveau(int niveau) { ... }
    //            Son intérêt : la classe VÉRIFIE la valeur avant de l'accepter.
    //            Le this est obligatoire : le paramètre a le même nom.
    //
    // On ne met pas un setter partout : c'est un choix. Ici, pas de setter
    // pour pointsDeVie (on ne perd des PV qu'en se faisant attaquer) ni pour
    // capture (on passe par capturer()).

    public String getNom() {
        return nom;
    }

    public int getNiveau() {
        return niveau;
    }

    public int getPointsDeVie() {
        return pointsDeVie;
    }

    public boolean getCapture() {
        return capture;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    // Le setter refuse un niveau impossible.
    public void setNiveau(int niveau) {
        if (niveau >= 1 && niveau <= 100) {
            this.niveau = niveau;
        } else {
            System.out.println("Niveau invalide : " + niveau);
        }
    }

    // ==========================================================================
    // CM2 · 3. toString()
    // ==========================================================================
    //
    // Toute classe hérite de toString() (elle vient d'Object). Sans la
    // redéfinir, System.out.println(pikachu) affiche un code illisible,
    // du genre Pokemon@1b6d3586.
    //
    // On la redéfinit pour qu'elle RETOURNE (return, pas println !) une
    // description de l'objet.
    //
    // Le type (getType()) a été ajouté au CM4 : voir CM4 · 1.
    //
    // Elle est appelée TOUTE SEULE dans deux cas :
    //   System.out.println(pikachu);        // comme println(pikachu.toString())
    //   "Mon starter : " + pikachu          // dans une concaténation

    @Override
    public String toString() {
        return nom + " | " + getType() + " | niv. " + niveau + " | PV : " + pointsDeVie + " | capturé : " + capture;
    }

    // ==========================================================================
    // CM2 · 4. @Override
    // ==========================================================================
    //
    // REDÉFINIR une méthode, c'est la réécrire avec EXACTEMENT la même
    // signature que dans la classe mère :
    //
    //      public       String        toString      ()
    //      visibilité   type retour   nom           paramètres
    //
    // @Override, écrit juste au-dessus, demande au compilateur de VÉRIFIER
    // qu'on redéfinit bien une méthode qui existe chez la mère.
    //
    // Sans @Override, une faute de frappe passe sans erreur :
    //   public String tostring()   → nouvelle méthode, jamais appelée par println !
    // Avec @Override, le compilateur la refuse :
    //   error: method does not override or implement a method from a supertype
    //
    // Dans ce fichier : @Override sur toString() et equals(), qui viennent d'Object.

    // ==========================================================================
    // CM2 · 5. Comparer deux objets : == et equals()
    // ==========================================================================
    //
    //   ==        → est-ce LE MÊME objet ? (compare les références / adresses )
    //   equals()  → ont-ils LE MÊME CONTENU ? (compare les valeurs)
    //
    //   Pokemon a = new PokemonNormal("Ronflex", 30, 100);
    //   Pokemon b = new PokemonNormal("Ronflex", 30, 100);
    //   a == b        → false : deux « new », donc deux objets
    //   a.equals(b)   → true  : même nom, même niveau, mêmes PV
    //
    // Deux String se comparent TOUJOURS avec equals(), jamais avec ==.
    //
    // Les étapes d'equals() :
    //   1. Le paramètre est un Object (sinon ce n'est pas une redéfinition).
    //   2. On le convertit en Pokemon : (Pokemon) obj.
    //   3. On vérifie qu'il n'est pas null.
    //   4. On compare les attributs un par un.

    @Override
    public boolean equals(Object obj) {
        Pokemon autre = (Pokemon) obj;
        if (autre == null) {
            return false;
        } else {
            return nom.equals(autre.nom) && niveau == autre.niveau && pointsDeVie == autre.pointsDeVie;
        }
    }

    // ==========================================================================
    // CM2 · 6. static
    // ==========================================================================
    //
    // Un attribut normal existe en un exemplaire PAR OBJET : chaque Pokémon
    // a son id.
    // Un attribut static existe en UN SEUL exemplaire, partagé par toute la
    // classe : il n'y a qu'un compteur pour tous les Pokémon.
    //
    // On l'utilise par le NOM DE LA CLASSE, sans objet :
    //   Pokemon.getNombreDePokemon()
    //
    // Une méthode static ne peut PAS lire nom, niveau… : elle n'est liée à
    // aucun Pokémon, elle ne sait pas de quel nom on parle.
    //   error: non-static variable nom cannot be referenced from a static context
    //
    // Le compteur augmente dans le constructeur Pokemon(String, int, int),
    // et seulement là : les autres constructeurs passent par lui avec this(...),
    // donc chaque Pokémon est compté une seule fois.

    private int id;                                // un par Pokémon : son numéro
    private static int nombreDePokemon = 0;        // un seul pour toute la classe

    public static int getNombreDePokemon() {
        return nombreDePokemon;
    }

    public int getId() {
        return id;
    }

    // ##########################################################################
    // ##                                                                      ##
    // ##   CM3 — HÉRITAGE                                                     ##
    // ##                                                                      ##
    // ##########################################################################

    // ==========================================================================
    // CM3 · 1. L'héritage : protected et Object
    // ==========================================================================
    //
    // Pokemon est la classe MÈRE (super-classe) de PokemonFeu, PokemonEau et
    // PokemonPlante, ses classes FILLES (sous-classes).
    //
    // Une fille ne voit pas ce qui est private chez sa mère. Si nom était
    // private, PokemonFeu ne pourrait pas écrire nom dans attiser() :
    //   error: nom has private access in Pokemon
    //
    // D'où protected : accessible dans la classe ET dans toutes ses filles
    // (et petites-filles). C'est pour ça que nom, niveau, pointsDeVie et
    // capture sont protected, tout en haut du fichier.
    //
    // Ce dont les filles n'ont pas besoin reste private : id, nombreDePokemon,
    // subirDegats. Ils EXISTENT quand même dans un PokemonFeu (il a bien un
    // id), mais PokemonFeu ne peut pas y toucher directement.
    //
    // Petite nuance : protected est aussi ouvert à tout le même package (le
    // même dossier). C'est pour ça que le Main de ce dossier pourrait lire
    // pikachu.nom. Pour l'examen, retiens la définition du cours.
    //
    // OBJECT : toute classe a une mère. Sans extends, c'est Object, la mère
    // de toutes les classes Java. toString() et equals() viennent de là.

    // ==========================================================================
    // CM3 · 3. Overriding : final
    // ==========================================================================
    //
    // (CM3 · 2, l'héritage à tous les niveaux, est dans PokemonFeuVol.java.
    //  La redéfinition et super sont dans PokemonFeu.java.)
    //
    // Une méthode final est héritée par les filles, mais elles n'ont PAS le
    // droit de la redéfinir. Ici, aucun type de Pokémon ne peut changer la
    // règle du K.O. Si PokemonFeu essayait :
    //   error: estKO() in PokemonFeu cannot override estKO() in Pokemon
    //     overridden method is final

    public final boolean estKO() {
        return pointsDeVie == 0;
    }

    // ##########################################################################
    // ##                                                                      ##
    // ##   CM4 — CLASSES ABSTRAITES ET INTERFACES                             ##
    // ##                                                                      ##
    // ##########################################################################

    // ==========================================================================
    // CM4 · 1. La classe abstraite et la méthode abstraite getType()
    // ==========================================================================
    //
    // Une méthode a deux parties :
    //   - sa SIGNATURE dit QUOI (le service rendu) : public String getType()
    //   - son CORPS dit COMMENT (la façon de le rendre) : { return "Feu"; }
    //
    // Une méthode ABSTRAITE n'a PAS de corps : juste la signature et un « ; ».
    // Elle dit « tout Pokémon a un type », sans dire lequel.
    //
    // Les trois règles :
    //   1. Une classe qui contient une méthode abstraite est OBLIGATOIREMENT
    //      abstraite (le mot abstract tout en haut, sur la classe). Sinon :
    //      error: Pokemon is not abstract and does not override abstract method getType() in Pokemon
    //   2. Une classe sans méthode abstraite PEUT quand même être abstraite.
    //   3. Une classe abstraite ne peut PAS être instanciée :
    //      new Pokemon("Pikachu", 25, 55)
    //      → error: Pokemon is abstract; cannot be instantiated
    //      Logique : dans le jeu, un Pokémon a toujours un type.
    //
    // C'est une IMPLÉMENTATION PARTIELLE : presque tout est écrit ici
    // (attributs, constructeurs, attaquer, toString…), seul getType() est
    // laissé vide. Chaque fille CONCRÈTE doit le compléter. Si elle oublie :
    //   error: PokemonElectrik is not abstract and does not override abstract method getType() in Pokemon
    //
    // toString(), plus haut, appelle getType() alors qu'elle n'a pas de corps
    // ici. Ça marche : l'objet est toujours d'une classe concrète, et Java
    // exécute SA version de getType() (le polymorphisme du CM3).
    //
    // Le TYPE Pokemon reste utilisable : Pokemon[] equipe = new Pokemon[6]
    // crée un tableau de cases vides, pas un Pokemon.
    //
    // Avec un corps, c'est refusé :
    //   public abstract String getType() { return "Normal"; }
    //   → error: abstract methods cannot have a body

    public abstract String getType();
}
