# Exercice — La méthode `toString()`

**Cours** : CM2 p. 20-23
**Fichiers** : `Pokemon.java`, `Main.java`
**Point de départ** : ton projet `Pokemon` à la fin de l'exercice sur les getters et les setters. Si tu ne
l'as plus, recopie le code de l'annexe, à la fin de ce fichier.

## Objectif

Permettre d'afficher un Pokémon directement avec `println`, en redéfinissant `toString()`.

## Avant de commencer


- Crée un nouveau dossier vide avec un fichier pour la classe Pokemon et un fichier pour le Main. Copie tout le code qui
est à la fin de ce fichier dans le nouveau fichier Pokemon. Ce sera la base de départ pour l'exercice
- Écris tes réponses dans une fichier `Reponses.txt`, sous le titre « CM2 — toString ».
- Avant chaque lancement, note ce que tu penses voir s'afficher.
- Quand une étape donne un résultat faux, le sujet le dit (« c'est voulu »).

---

## Exercice 1 — Afficher un objet sans `toString()` (p. 21)

Copie le code ci-dessous dans le fichier Main que tu viens de créer, puis lance **sans modifier `Pokemon`**. Trois lignes
affichent `Pokemon@` suivi de caractères qui changent à chaque exécution : c'est voulu. Note le résultat
dans `Reponses.txt`.

```java
Pokemon pikachu = new Pokemon("Pikachu", 25, 55);
Pokemon evoli = new Pokemon("Évoli");

System.out.println(pikachu);
System.out.println(evoli);

String fiche = "Fiche Pokédex : " + evoli;
System.out.println(fiche);
```

## Exercice 2 — Redéfinir `toString()` (p. 22-23)

1. Ajoute à `Pokemon` cette méthode, avec `@Override` sur la ligne du dessus :

   ```java
   public String toString()
   ```

   Elle **retourne** la chaîne `<nom> | niv. <niveau> | PV : <pointsDeVie> | capturé : <capture>`. Elle
   n'affiche rien.

2. Relance sans changer le `main`.

**Résultat attendu**

```
Pikachu | niv. 25 | PV : 55 | capturé : false
Évoli | niv. 1 | PV : 10 | capturé : false
Fiche Pokédex : Évoli | niv. 1 | PV : 10 | capturé : false
```

## Exercice 3 — Réutiliser `toString()` dans `afficher()`

1. `afficher()` et `toString()` fabriquent maintenant le même texte. Réécris le corps d'`afficher()` en
   une seule ligne, qui affiche le résultat de `toString()`.
2. Remplace le contenu du `main` par :

```java
Pokemon pikachu = new Pokemon("Pikachu", 25, 55);
pikachu.afficher();
pikachu.capturer();
pikachu.afficher();
System.out.println("Fiche Pokédex : " + pikachu);
```

**Résultat attendu**

```
Pikachu | niv. 25 | PV : 55 | capturé : false
Pikachu est capturé !
Pikachu | niv. 25 | PV : 55 | capturé : true
Fiche Pokédex : Pikachu | niv. 25 | PV : 55 | capturé : true
```

---

## Questions

Réponds par écrit dans `Reponses.txt`.

1. À l'exercice 1, d'où venait la `toString()` qui affichait `Pokemon@...` ? (p. 22)
2. Ton `main` n'écrit jamais `pikachu.toString()`. Qui l'appelle dans `println(pikachu)` ? Et dans
   `"Fiche Pokédex : " + evoli` ?
3. Pourquoi `toString()` retourne-t-elle une `String` au lieu de l'afficher ? Quelle ligne de ton `main`
   serait impossible sinon ?
4. Quel est l'intérêt de l'exercice 3 ? Si on veut afficher `PV : 43/55` au lieu de `PV : 43`, combien
   d'endroits faut-il modifier ?

---

## Annexe — Code de départ

À n'utiliser que si tu n'as plus ton projet de la fin de l'exercice sur les getters et les setters.
`Pokemon.java` :

```java
public class Pokemon {
    private String nom;
    private int niveau;
    private int pointsDeVie;
    private boolean capture;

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
    }

    public Pokemon(Pokemon autre) {
        this(autre.nom, autre.niveau, autre.pointsDeVie);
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
        System.out.println(this.nom + " | niv. " + this.niveau + " | PV : " + this.pointsDeVie + " | capturé : " + this.capture);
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
