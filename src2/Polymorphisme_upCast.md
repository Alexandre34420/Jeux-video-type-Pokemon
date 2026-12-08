# Exercice — Le polymorphisme et l'UpCast

**Cours** : CM3 p. 21-31
**Fichiers** : `PokemonEau.java` (nouveau), `PokemonPlante.java` (nouveau), `Main.java`
**Point de départ** : ton projet à la fin de l'exercice sur l'overriding. Si tu ne l'as plus, recopie le
code de l'annexe, à la fin de ce fichier.

## Objectif

Ranger des Pokémon de types différents dans une même équipe, et les faire agir chacun à sa façon avec une
seule boucle.

## Avant de commencer

- Écris tes réponses dans `Reponses.txt`, sous le titre « CM3 — UpCast ».
- Avant chaque lancement, note ce que tu penses voir s'afficher.
- Quand une étape ne doit pas compiler ou donne un résultat faux, le sujet le dit (« c'est voulu »).

---

## Exercice 1 — Un UpCast (p. 23-25)

Remplace le contenu du `main` par le code ci-dessous, puis lance.

```java
Pokemon starter = new PokemonFeu("Salamèche", 12, 39, 3);
Pokemon ronflex = new Pokemon("Ronflex", 30, 100);
starter.afficher();
starter.attaquer(ronflex);
```

**Résultat attendu**

```
Salamèche | niv. 12 | PV : 39 | capturé : false
  Type Feu, flamme : 3
Salamèche lance Flammèche !
Salamèche attaque Ronflex : 12 dégâts.
```

## Exercice 2 — La limite de l'UpCast (p. 26)

**À tester** : ajoute cette ligne à la fin du `main`. Ce code ne doit **pas** compiler, c'est voulu.
Recopie le message d'erreur dans `Reponses.txt`, puis retire la ligne.

```java
starter.attiser();
```

## Exercice 3 — Deux nouveaux types

Crée les classes `PokemonEau` et `PokemonPlante`, filles de `Pokemon`, chacune dans son propre fichier.
Elles n'ont pas d'attribut en plus. Chacune contient :

- un constructeur public `(String nom, int niveau, int pointsDeVie)`, qui appelle le constructeur de la
  mère avec `super(...)` ;
- une redéfinition de `public void attaquer(Pokemon cible)`, avec `@Override`, qui affiche le message
  ci-dessous, puis appelle la méthode `attaquer` de la mère.

| Classe | Message |
| --- | --- |
| `PokemonEau` | `<nom> lance Pistolet à O !` |
| `PokemonPlante` | `<nom> lance Fouet Lianes !` |

## Exercice 4 — L'équipe (p. 27-31)

Remplace le contenu du `main` par le code ci-dessous, puis lance.

```java
Pokemon[] equipe = new Pokemon[5];
equipe[0] = new Pokemon("Pikachu", 25, 55);
equipe[1] = new PokemonFeu("Salamèche", 12, 39, 3);
equipe[2] = new PokemonEau("Carapuce", 10, 44);
equipe[3] = new PokemonPlante("Bulbizarre", 11, 45);
equipe[4] = new PokemonFeuVol("Dracaufeu", 36, 78, 9);

Pokemon ronflex = new Pokemon("Ronflex", 30, 100);
for (int i = 0; i < 5; i++) {
    equipe[i].attaquer(ronflex);
}
ronflex.afficher();
```

**Résultat attendu**

```
Pikachu attaque Ronflex : 25 dégâts.
Salamèche lance Flammèche !
Salamèche attaque Ronflex : 12 dégâts.
Carapuce lance Pistolet à O !
Carapuce attaque Ronflex : 10 dégâts.
Bulbizarre lance Fouet Lianes !
Bulbizarre attaque Ronflex : 11 dégâts.
Dracaufeu lance Flammèche !
Dracaufeu attaque Ronflex : 36 dégâts.
Ronflex | niv. 30 | PV : 6 | capturé : false
```

## Exercice 5 — Afficher l'équipe

À la fin du `main`, affiche la ligne `--- Mon équipe ---`, puis écris une boucle `for` qui appelle
`afficher()` sur chaque Pokémon de l'équipe. Lance.

**Résultat attendu**

```
Pikachu attaque Ronflex : 25 dégâts.
Salamèche lance Flammèche !
Salamèche attaque Ronflex : 12 dégâts.
Carapuce lance Pistolet à O !
Carapuce attaque Ronflex : 10 dégâts.
Bulbizarre lance Fouet Lianes !
Bulbizarre attaque Ronflex : 11 dégâts.
Dracaufeu lance Flammèche !
Dracaufeu attaque Ronflex : 36 dégâts.
Ronflex | niv. 30 | PV : 6 | capturé : false
--- Mon équipe ---
Pikachu | niv. 25 | PV : 55 | capturé : false
Salamèche | niv. 12 | PV : 39 | capturé : false
  Type Feu, flamme : 3
Carapuce | niv. 10 | PV : 44 | capturé : false
Bulbizarre | niv. 11 | PV : 45 | capturé : false
Dracaufeu | niv. 36 | PV : 78 | capturé : false
  Type Feu, flamme : 9
```

---

## Questions

Réponds par écrit dans `Reponses.txt`.

1. Qu'est-ce que le polymorphisme, d'après ton cours ? Dans ton projet, quelle est « l'interface unique »,
   et quels sont les « différents types » ? (p. 22)
2. Qu'est-ce qu'un UpCast ? Dans `Pokemon starter = new PokemonFeu(...)`, quel est le type de la variable ?
   Le type de l'objet ? Pourquoi n'a-t-on rien à écrire de plus ? (p. 23)
3. À l'exercice 1, `starter` est déclaré `Pokemon`. Quelle version d'`afficher()` s'est exécutée ?
   Pourquoi ? (p. 25)
4. À l'exercice 2, l'objet est bien un `PokemonFeu`. Pourquoi `attiser()` est-elle refusée ? (p. 26)
5. Complète la phrase : « La variable décide de ……, l'objet décide de …… ».
6. Dans la boucle de l'exercice 4, `equipe[i]` est toujours de type `Pokemon`. Comment Java choisit-il la
   bonne version d'`attaquer` ? Pour Dracaufeu, dans quelle classe est écrite la version exécutée ?
7. Pourquoi le tableau doit-il être de type `Pokemon[]` ? Que se passerait-il avec un tableau
   `PokemonFeu[]` ? (p. 28-29)
8. Pour ajouter à l'équipe un Pokémon d'un nouveau type, Électrik, que faut-il écrire ? Faut-il modifier
   les boucles ?

---

## Annexe — Code de départ

À n'utiliser que si tu n'as plus ton projet de la fin de l'exercice sur l'overriding. Un fichier par classe :

`Pokemon.java` :

```java
public class Pokemon {
    protected String nom;
    protected int niveau;
    protected int pointsDeVie;
    protected boolean capture;
    private int id;
    private static int nombreDePokemon = 0;

    public Pokemon() {
        this("MissingNo.", 1, 10);
    }

    public Pokemon(String nom) {
        this(nom, 1, 10);
    }

    public Pokemon(String nom, int niveau, int pointsDeVie) {
        this.nom = nom;
        this.niveau = niveau;
        this.pointsDeVie = pointsDeVie;
        nombreDePokemon++;
        this.id = nombreDePokemon;
    }

    public Pokemon(Pokemon autre) {
        this(autre.nom, autre.niveau, autre.pointsDeVie);
    }

    public static int getNombreDePokemon() {
        return nombreDePokemon;
    }

    public int getId() {
        return id;
    }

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

    public void setNiveau(int niveau) {
        if (niveau >= 1 && niveau <= 100) {
            this.niveau = niveau;
        } else {
            System.out.println("Niveau invalide : " + niveau);
        }
    }

    public void afficher() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return nom + " | niv. " + niveau + " | PV : " + pointsDeVie + " | capturé : " + capture;
    }

    @Override
    public boolean equals(Object obj) {
        Pokemon autre = (Pokemon) obj;
        if (autre == null) {
            return false;
        } else {
            return nom.equals(autre.nom) && niveau == autre.niveau && pointsDeVie == autre.pointsDeVie;
        }
    }

    public void capturer() {
        capture = true;
        System.out.println(nom + " est capturé !");
    }

    public int experience() {
        return niveau * niveau * niveau;
    }

    private boolean subirDegats(int degats) {
        pointsDeVie = pointsDeVie - degats;
        if (pointsDeVie < 0) {
            pointsDeVie = 0;
        }
        return pointsDeVie == 0;
    }

    public void attaquer(Pokemon cible) {
        System.out.println(nom + " attaque " + cible.nom + " : " + niveau + " dégâts.");
        boolean ko = cible.subirDegats(niveau);
        if (ko) {
            System.out.println(cible.nom + " est K.O. !");
        }
    }
}
```

`PokemonFeu.java` :

```java
public class PokemonFeu extends Pokemon {
    private int flamme;

    public PokemonFeu(String nom, int niveau, int pointsDeVie, int flamme) {
        super(nom, niveau, pointsDeVie);
        this.flamme = flamme;
    }

    public int getFlamme() {
        return flamme;
    }

    public void attiser() {
        flamme++;
        System.out.println(nom + " attise sa flamme : " + flamme);
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println("  Type Feu, flamme : " + flamme);
    }

    @Override
    public void attaquer(Pokemon cible) {
        System.out.println(nom + " lance Flammèche !");
        super.attaquer(cible);
    }
}
```

`PokemonFeuVol.java` :

```java
public class PokemonFeuVol extends PokemonFeu {
    public PokemonFeuVol(String nom, int niveau, int pointsDeVie, int flamme) {
        super(nom, niveau, pointsDeVie, flamme);
    }

    public void voler() {
        System.out.println(nom + " s'envole et survole la région !");
    }
}
```
